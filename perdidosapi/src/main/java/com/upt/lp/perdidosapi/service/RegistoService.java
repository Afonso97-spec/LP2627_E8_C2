package com.upt.lp.perdidosapi.service;

import java.util.List;
import java.util.Objects;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.upt.lp.perdidosapi.entity.Categoria;
import com.upt.lp.perdidosapi.entity.Estado;
import com.upt.lp.perdidosapi.entity.Marca;
import com.upt.lp.perdidosapi.entity.Registo;
import com.upt.lp.perdidosapi.entity.SubCategoria;
import com.upt.lp.perdidosapi.entity.Utilizador;

import com.upt.lp.perdidosapi.entityDTOs.RegistoDTO;
import com.upt.lp.perdidosapi.entityDTOs.HistoricoRegistosDTO;

import com.upt.lp.perdidosapi.mapper.RegistoMapper;

import com.upt.lp.perdidosapi.repository.AdministradorRepository;
import com.upt.lp.perdidosapi.repository.CategoriaRepository;
import com.upt.lp.perdidosapi.repository.MarcaRepository;
import com.upt.lp.perdidosapi.repository.RegistoRepository;
import com.upt.lp.perdidosapi.repository.SubcategoriaRepository;
import com.upt.lp.perdidosapi.repository.UtilizadorRepository;

@Service
@Transactional(readOnly = true)
public class RegistoService {

    private final RegistoRepository repository;

    private final AdministradorRepository
            administradorRepository;

    private final UtilizadorRepository
            utilizadorRepository;

    private final CategoriaRepository
            categoriaRepository;

    private final SubcategoriaRepository
            subcategoriaRepository;

    private final MarcaRepository
            marcaRepository;

    public RegistoService(
            RegistoRepository repository,
            AdministradorRepository administradorRepository,
            UtilizadorRepository utilizadorRepository,
            CategoriaRepository categoriaRepository,
            SubcategoriaRepository subcategoriaRepository,
            MarcaRepository marcaRepository) {

        this.repository = repository;

        this.administradorRepository =
                administradorRepository;

        this.utilizadorRepository =
                utilizadorRepository;

        this.categoriaRepository =
                categoriaRepository;

        this.subcategoriaRepository =
                subcategoriaRepository;

        this.marcaRepository =
                marcaRepository;
    }

    /**
     * Lista os registos de acordo com o perfil.
     */
    public List<RegistoDTO> listar() {

        var conta = AutenticacaoService.atual();

        List<Registo> lista;

        if (conta.administrador()) {

            lista = repository.findAll();

        } else {

            lista = repository.findByUtilizador_Codigo(
                    conta.codigo()
            );
        }

        return lista.stream()
                .map(RegistoMapper::toDTO)
                .toList();
    }

    /**
     * Consulta um registo pelo ID.
     */
    public RegistoDTO obterRegisto(long id) {

        return RegistoMapper.toDTO(
                procurarRegisto(id)
        );
    }

    /**
     * Cria um novo registo.
     */
    @Transactional
    public RegistoDTO criarRegisto(RegistoDTO dto) {

        if (dto.estado() == Estado.RECUPERADO) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Só um registo perdido existente "
                    + "pode ser marcado como recuperado."
            );
        }

        dto = aplicarPerfil(dto, null);

        validarRegisto(dto);

        Registo registo = RegistoMapper.toEntity(dto);

        associarEntidades(registo, dto);

        return RegistoMapper.toDTO(
                repository.save(registo)
        );
    }

    /**
     * Garante que o registo pertence
     * ao utilizador autenticado.
     */
    private Registo doProprietario(long id) {

        var conta = AutenticacaoService.atual();

        if (conta.administrador()) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Apenas o proprietário pode "
                    + "alterar este registo."
            );
        }

        return repository.procurarParaAlterar(
                id,
                conta.codigo()
        )
        .orElseThrow(() ->
                inexistente("Registo", id)
        );
    }

    /**
     * Marca um objeto perdido como recuperado.
     */
    @Transactional
    public RegistoDTO recuperar(long id) {

        Registo registo = doProprietario(id);

        if (registo.getEstado() == Estado.RECUPERADO) {

            return RegistoMapper.toDTO(registo);
        }

        if (registo.getEstado() != Estado.PERDIDO) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Só pode confirmar a recuperação "
                    + "de um objeto perdido."
            );
        }

        registo.setEstado(Estado.RECUPERADO);

        return RegistoMapper.toDTO(
                repository.save(registo)
        );
    }

    /**
     * Atualiza os dados de um registo.
     */
    @Transactional
    public RegistoDTO atualizarDTO(
            long id,
            RegistoDTO dto) {

        Registo registo = doProprietario(id);

        dto = aplicarPerfil(dto, registo);

        validarRegisto(dto);

        if (!registo.getUtilizador()
                .getCodigo()
                .equals(dto.utilizadorId())) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Só pode alterar registos "
                    + "realizados por si."
            );
        }

        RegistoMapper.atualizarCampos(dto, registo);

        associarEntidades(registo, dto);

        Registo guardado = repository.save(registo);

        return RegistoMapper.toDTO(guardado);
    }

    /**
     * Consulta o histórico global de registos.
     */
    public HistoricoRegistosDTO consultarHistorico() {

        List<RegistoDTO> registos =
                repository.findAllByOrderByDataDescHoraDesc()
                        .stream()
                        .map(RegistoMapper::toDTO)
                        .toList();

        String mensagem = "";

        if (registos.isEmpty()) {

            mensagem =
                    "Não existem ocorrências registadas.";
        }

        return new HistoricoRegistosDTO(
                mensagem,
                registos
        );
    }

    /**
     * Elimina um registo.
     * Operação exclusiva do administrador.
     */
    @Transactional
    public void eliminarRegisto(long id) {

        var conta = AutenticacaoService.atual();

        if (!conta.administrador()
                || !administradorRepository.existsById(
                        conta.codigo()
                )) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Apenas administradores podem "
                    + "eliminar registos."
            );
        }

        Registo registo = procurarRegisto(id);

        repository.delete(registo);
    }

    /**
     * Procura um registo na base de dados.
     */
    private Registo procurarRegisto(long id) {

        Registo registo =
                repository.findById(id).orElse(null);

        var conta = AutenticacaoService.atual();

        if (registo == null
                || (!conta.administrador()

                && registo.getUtilizador()
                        .getCodigo() != conta.codigo())) {

            throw inexistente("Registo", id);
        }

        return registo;
    }

    /**
     * Verifica os campos obrigatórios.
     */
    private void validarRegisto(RegistoDTO dto) {

        if (dto.utilizadorId() == null
                || dto.categoriaId() == null
                || dto.subcategoriaId() == null
                || dto.titulo() == null
                || dto.titulo().isBlank()
                || dto.descricao() == null
                || dto.descricao().isBlank()
                || dto.data() == null
                || dto.estado() == null) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Os campos utilizadorId, categoriaId, "
                    + "subcategoriaId, titulo, descricao, "
                    + "data e estado são obrigatórios."
            );
        }
    }

    /**
     * Associa as entidades ao registo.
     */
    private void associarEntidades(
            Registo registo,
            RegistoDTO dto) {

        Utilizador utilizador =
                utilizadorRepository
                        .findById(dto.utilizadorId())
                        .orElse(null);

        if (utilizador == null) {

            throw inexistente(
                    "Utilizador",
                    dto.utilizadorId()
            );
        }

        Categoria categoria =
                categoriaRepository
                        .findById(dto.categoriaId())
                        .orElse(null);

        if (categoria == null) {

            throw inexistente(
                    "Categoria",
                    dto.categoriaId()
            );
        }

        SubCategoria subcategoria = null;

        if (dto.subcategoriaId() != null) {

            subcategoria =
                    subcategoriaRepository
                            .findById(dto.subcategoriaId())
                            .orElse(null);

            if (subcategoria == null) {

                throw inexistente(
                        "Subcategoria",
                        dto.subcategoriaId()
                );
            }

            if (!Objects.equals(
                    subcategoria.getCategoria().getId(),
                    categoria.getId())) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "A subcategoria indicada não pertence "
                        + "à categoria escolhida."
                );
            }
        }

        Marca marca = null;

        if (dto.marcaId() != null) {

            marca = marcaRepository
                    .findById(dto.marcaId())
                    .orElse(null);

            if (marca == null) {

                throw inexistente(
                        "Marca",
                        dto.marcaId()
                );
            }
        }

        registo.setUtilizador(utilizador);

        registo.setCategoria(categoria);

        registo.setSubcategoria(subcategoria);

        registo.setMarca(marca);
    }

    /**
     * Cria uma exceção para entidades inexistentes.
     */
    private ResponseStatusException inexistente(
            String entidade,
            long id) {

        return new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                entidade + " inexistente: " + id
        );
    }

    /**
     * Aplica as permissões do perfil autenticado.
     */
    private RegistoDTO aplicarPerfil(
            RegistoDTO dto,
            Registo original) {

        var conta = AutenticacaoService.atual();

        if (conta.administrador()) {
            return dto;
        }

        // Impede o utilizador de criar registos
        // em nome de outra pessoa.

        if (dto.utilizadorId() != null
                && dto.utilizadorId() != conta.codigo()) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Utilizador incorreto."
            );
        }

        // Permite criar objetos perdidos e encontrados.

        if (original == null) {

            if (dto.estado() != Estado.PERDIDO
                    && dto.estado() != Estado.ENCONTRADO) {

                throw new ResponseStatusException(
                        HttpStatus.BAD_REQUEST,
                        "Escolhe PERDIDO ou ENCONTRADO."
                );
            }

        } else if (dto.estado() != original.getEstado()) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Estado não permitido."
            );
        }

        return new RegistoDTO(
                null,
                conta.codigo(),
                dto.titulo(),
                dto.descricao(),
                dto.categoriaId(),
                dto.subcategoriaId(),
                dto.marcaId(),
                dto.local(),
                dto.data(),
                dto.hora(),
                dto.estado()
        );
    }
}