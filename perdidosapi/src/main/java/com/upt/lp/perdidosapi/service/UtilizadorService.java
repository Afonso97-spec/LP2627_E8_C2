package com.upt.lp.perdidosapi.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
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
    private final PasswordEncoder passwordEncoder;

    public UtilizadorService(
            UtilizadorRepository utilizadorRepository,
            PasswordEncoder passwordEncoder) {
        this.utilizadorRepository = utilizadorRepository;
        this.passwordEncoder = passwordEncoder;
    }

    /**
     * Regista um Utilizador, guardando a palavra-passe como hash.
     */
    public UtilizadorDTO registarUtilizador(CriarUtilizadoresDTO dto) {
        if (dto == null
                || dto.nome() == null || dto.nome().isBlank()
                || dto.email() == null || dto.email().isBlank()
                || dto.password() == null || dto.password().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Nome, email e palavra-passe são obrigatórios.");
        }

        String emailLimpo = dto.email().trim();

        if (!emailLimpo.contains("@")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O email introduzido não é válido.");
        }

        if (utilizadorRepository.existsByEmailIgnoreCase(emailLimpo)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe uma conta com esse email.");
        }

        String passwordHash = passwordEncoder.encode(dto.password());

        Utilizador novoUtilizador =
                UtilizadorMapper.toEntity(dto, passwordHash);

        Utilizador guardado = utilizadorRepository.save(novoUtilizador);

        return UtilizadorMapper.toDTO(guardado);
    }

    /**
     * Consulta um Utilizador pelo seu código.
     */
    public UtilizadorDTO obterUtilizador(long codigo) {
        Utilizador utilizador =
                utilizadorRepository.findById(codigo).orElse(null);

        if (utilizador == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Utilizador inexistente: " + codigo);
        }

        return UtilizadorMapper.toDTO(utilizador);
    }

    /**
     * Lista os Utilizadores.
     */
    public List<UtilizadorDTO> listarUtilizadores() {
        return utilizadorRepository.findAll()
                .stream()
                .map(UtilizadorMapper::toDTO)
                .toList();
    }
}