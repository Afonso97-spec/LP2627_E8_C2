package com.upt.lp.perdidosapi.service;

import jakarta.persistence.EntityManager;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.upt.lp.perdidosapi.entity.Administrador;
import com.upt.lp.perdidosapi.entityDTOs.AdministradorDTO;
import com.upt.lp.perdidosapi.entityDTOs.CriarAdministradorDTO;
import com.upt.lp.perdidosapi.repository.AdministradorRepository;

@Service
@Transactional(readOnly = true)
public class AdministradorService {

    private final AdministradorRepository repository;
    private final EntityManager entityManager;
    private final PasswordEncoder passwordEncoder;

    public AdministradorService(
            AdministradorRepository repository,
            EntityManager entityManager,
            PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.entityManager = entityManager;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AdministradorDTO criarAdministrador(CriarAdministradorDTO dto) {
        if (dto == null
                || dto.codigoFuncionario() == null
                || dto.codigoFuncionario() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Indica um código de funcionário positivo.");
        }

        if (dto.nome() == null || dto.nome().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O nome do administrador é obrigatório.");
        }

        if (dto.email() == null
                || !dto.email().trim().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Indica um email válido.");
        }

        if (dto.password() == null || dto.password().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A palavra-passe do administrador é obrigatória.");
        }

        if (repository.existsById(dto.codigoFuncionario())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe um administrador com esse código.");
        }

        String passwordHash = passwordEncoder.encode(dto.password());

        Administrador administrador = new Administrador(
                dto.codigoFuncionario(),
                dto.nome().trim(),
                dto.email().trim(),
                passwordHash);

        entityManager.persist(administrador);

        return toDTO(administrador);
    }

    public AdministradorDTO obterAdministrador(long codigoFuncionario) {
        Administrador administrador = repository.findById(codigoFuncionario)
                .orElse(null);

        if (administrador == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Administrador inexistente: " + codigoFuncionario);
        }

        return toDTO(administrador);
    }

    private AdministradorDTO toDTO(Administrador administrador) {
        return new AdministradorDTO(
                administrador.getCodigoFuncionario(),
                administrador.getNome(),
                administrador.getEmail());
    }
}