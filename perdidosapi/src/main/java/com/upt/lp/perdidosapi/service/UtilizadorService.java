package com.upt.lp.perdidosapi.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.upt.lp.perdidosapi.entity.Utilizador;
import com.upt.lp.perdidosapi.entityDTOs.CriarUtilizadoresDTO;
import com.upt.lp.perdidosapi.entityDTOs.UtilizadorDTO;
import com.upt.lp.perdidosapi.mapper.UtilizadorMapper;
import com.upt.lp.perdidosapi.repository.UtilizadorRepository;

@Service
public class UtilizadorService {

    private final UtilizadorRepository utilizadorRepository;

    private final AutenticacaoService autenticacao;

    /**
     * Construtor do serviço de utilizadores.
     *
     * @param utilizadorRepository repositório de utilizadores
     * @param autenticacao serviço de autenticação
     */
    public UtilizadorService(
            UtilizadorRepository utilizadorRepository,
            AutenticacaoService autenticacao) {

        this.utilizadorRepository = utilizadorRepository;
        this.autenticacao = autenticacao;
    }

    /**
     * Regista um novo utilizador.
     *
     * @param dto dados do utilizador
     * @return utilizador registado ou mensagem de erro
     */
    public UtilizadorDTO registarUtilizador(CriarUtilizadoresDTO dto) {

        if (dto == null
                || dto.nome() == null
                || dto.nome().isBlank()
                || dto.email() == null
                || dto.email().isBlank()
                || dto.password() == null
                || dto.password().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nome, email e palavra-passe são obrigatórios.");
        }

        String emailLimpo = dto.email().trim();

        if (!emailLimpo.matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O email introduzido não é válido.");
        }

        if (autenticacao.emailOcupado(emailLimpo)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe uma conta com esse email.");
        }

        String passwordHash =
                autenticacao.proteger(dto.password());

        Utilizador novoUtilizador =
                UtilizadorMapper.toEntity(dto, passwordHash);

        Utilizador guardado =
                utilizadorRepository.save(novoUtilizador);

        return UtilizadorMapper.toDTO(guardado);
    }

    /**
     * Consulta um utilizador através do seu código.
     *
     * @param codigo código do utilizador
     * @return utilizador encontrado ou mensagem de erro
     */
    public UtilizadorDTO obterUtilizador(long codigo) {

        Utilizador utilizador = utilizadorRepository
                .findById(codigo)
                .orElse(null);

        if (utilizador == null) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Utilizador inexistente: " + codigo);
        }

        return UtilizadorMapper.toDTO(utilizador);
    }

    /**
     * Lista todos os utilizadores registados.
     *
     * @return lista de utilizadores
     */
    public List<UtilizadorDTO> listarUtilizadores() {

        return utilizadorRepository.findAll()
                .stream()
                .map(UtilizadorMapper::toDTO)
                .toList();
    }
}