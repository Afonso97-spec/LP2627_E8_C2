package com.upt.lp.perdidosapi.service;

import java.util.List;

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
    private final AdministradorRepository administradorRepository;
    private final UtilizadorRepository utilizadorRepository;
    private final CategoriaRepository categoriaRepository;
    private final SubcategoriaRepository subcategoriaRepository;
    private final MarcaRepository marcaRepository;

    public RegistoService(
            RegistoRepository repository,
            AdministradorRepository administradorRepository,
            UtilizadorRepository utilizadorRepository,
            CategoriaRepository categoriaRepository,
            SubcategoriaRepository subcategoriaRepository,
            MarcaRepository marcaRepository) {

        this.repository = repository;
        this.administradorRepository = administradorRepository;
        this.utilizadorRepository = utilizadorRepository;
        this.categoriaRepository = categoriaRepository;
        this.subcategoriaRepository = subcategoriaRepository;
        this.marcaRepository = marcaRepository;
    }

    /**
     * Lista os registos disponíveis para a conta autenticada.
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
     * Consulta um registo pelo seu ID.
     */
    public RegistoDTO obterRegisto(long id) {

        return RegistoMapper.toDTO(
                procurarRegisto(id)
        );
    }

    /**
     * US01 / US05 - Registar um objeto perdido ou encontrado.
     */
    @Transactional
    public RegistoDTO criarRegisto(RegistoDTO dto) {

        if (dto.estado() == Estado.RECUPERADO) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Crie o registo como perdido ou encontrado "
                    + "antes de confirmar a recuperação."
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
     * Verifica se o registo pertence ao utilizador autenticado.
     */
    private Registo doProprietario(long id) {

        var conta = AutenticacaoService.atual();

        if (conta.administrador()) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Apenas o proprietário pode alterar este registo."
            );
        }

        return repository.procurarParaAlterar(
                id,
                conta.codigo()
        ).orElseThrow(() -> inexistente("Registo", id));
    }

    /**
     * Permite ao utilizador confirmar a recuperação
     * de um objeto perdido ou a devolução de um encontrado.
     */
    @Transactional
    public RegistoDTO recuperar(long id) {

        Registo registo = doProprietario(id);

        // Se já estiver recuperado, mantém o estado atual.
        if (registo.getEstado() == Estado.RECUPERADO) {

            return RegistoMapper.toDTO(registo);
        }

        // Aceita objetos perdidos e encontrados.
        if (registo.getEstado() != Estado.PERDIDO
                && registo.getEstado() != Estado.ENCONTRADO) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Só pode confirmar a recuperação de um objeto "
                    + "perdido ou a devolução de um encontrado."
            );
        }

        // Atualiza apenas o estado.
        registo.setEstado(Estado.RECUPERADO);

        return RegistoMapper.toDTO(
                repository.save(registo)
        );
    }

    /**
     * Edita um registo de objetos perdidos ou encontrados.
     */
    @Transactional
    public RegistoDTO atualizarDTO(long id, RegistoDTO dto) {

        Registo registo = doProprietario(id);

        dto = aplicarPerfil(dto, registo);

        validarRegisto(dto);

        if (!registo.getUtilizador()
                .getCodigo()
                .equals(dto.utilizadorId())) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Só pode alterar registos realizados por si."
            );
        }

        RegistoMapper.atualizarCampos(dto, registo);

        associarEntidades(registo, dto);

        Registo guardado = repository.save(registo);

        return RegistoMapper.toDTO(guardado);
    }

    /**
     * US03 - Consulta o histórico de registos
     * por ordem decrescente de data e hora.
     */
    public HistoricoRegistosDTO consultarHistorico() {

        List<RegistoDTO> registos =
                repository.findAllByOrderByDataDescHoraDesc()
                        .stream()
                        .map(RegistoMapper::toDTO)
                        .toList();

        String mensagem = "";

        if (registos.isEmpty()) {

            mensagem = "Não existem ocorrências registadas.";
        }

        return new HistoricoRegistosDTO(
                mensagem,
                registos
        );
    }

    /**
     * Elimina um registo após verificar
     * se a conta autenticada é de administrador.
     */
    @Transactional
    public void eliminarRegisto(long id) {

        var conta = AutenticacaoService.atual();

        if (!conta.administrador()
                || !administradorRepository.existsById(conta.codigo())) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Apenas administradores podem eliminar registos."
            );
        }

        Registo registo = procurarRegisto(id);

        repository.delete(registo);
    }

    /**
     * Procura um registo na base de dados.
     */
    private Registo procurarRegisto(long id) {

        Registo registo = repository.findById(id)
                .orElse(null);

        var conta = AutenticacaoService.atual();

        if (registo == null
                || (!conta.administrador()
                && registo.getUtilizador().getCodigo()
                != conta.codigo())) {

            throw inexistente("Registo", id);
        }

        return registo;
    }

    /**
     * Verifica os campos obrigatórios da ocorrência.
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
     * Associa ao registo as entidades indicadas
     * pelos respetivos identificadores.
     */
    private void associarEntidades(
            Registo registo,
            RegistoDTO dto) {

        Utilizador utilizador =
                utilizadorRepository.findById(
                        dto.utilizadorId()
                ).orElse(null);

        if (utilizador == null) {

            throw inexistente(
                    "Utilizador",
                    dto.utilizadorId()
            );
        }

        Categoria categoria =
                categoriaRepository.findById(
                        dto.categoriaId()
                ).orElse(null);

        if (categoria == null) {

            throw inexistente(
                    "Categoria",
                    dto.categoriaId()
            );
        }

        SubCategoria subcategoria = null;

        if (dto.subcategoriaId() != null) {

            subcategoria =
                    subcategoriaRepository.findById(
                            dto.subcategoriaId()
                    ).orElse(null);

            if (subcategoria == null) {

                throw inexistente(
                        "Subcategoria",
                        dto.subcategoriaId()
                );
            }

            if (!java.util.Objects.equals(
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

            marca = marcaRepository.findById(
                    dto.marcaId()
            ).orElse(null);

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
     * Cria uma exceção para indicar que uma
     * entidade não foi encontrada.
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
     * Determina o utilizador através da sessão autenticada.
     */
    private RegistoDTO aplicarPerfil(
            RegistoDTO dto,
            Registo original) {

        var conta = AutenticacaoService.atual();

        if (conta.administrador()) {

            return dto;
        }

        if (dto.utilizadorId() != null
                && dto.utilizadorId() != conta.codigo()) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Utilizador incorreto."
            );
        }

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