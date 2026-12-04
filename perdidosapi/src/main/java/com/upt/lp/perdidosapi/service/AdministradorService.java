package com.upt.lp.perdidosapi.service;

import jakarta.persistence.EntityManager;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.upt.lp.perdidosapi.entity.Administrador;
import com.upt.lp.perdidosapi.entityDTOs.AdministradorDTO;
import com.upt.lp.perdidosapi.repository.AdministradorRepository;

@Service
@Transactional(readOnly = true) //todos os métodos desta classe são apenas de leitura 
public class AdministradorService {

    private final AdministradorRepository repository;
    private final EntityManager entityManager;

    public AdministradorService(AdministradorRepository repository,
                                EntityManager entityManager) {
        this.repository = repository;
        this.entityManager = entityManager;
    }

    @Transactional
    public AdministradorDTO criarAdministrador(AdministradorDTO dto) {
        if (dto.codigoFuncionario() == null || dto.codigoFuncionario() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Indica um código de funcionário positivo.");
        }

        if (dto.nome() == null || dto.nome().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O nome do administrador é obrigatório.");
        }

        if (dto.email() == null //Verifica de forma mais rigorosa do que antes se o email tem texto antes do @
                || !dto.email().trim().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Indica um email válido.");
        }

        if (repository.existsById(dto.codigoFuncionario())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe um administrador com esse código.");
        }

        Administrador administrador = new Administrador(
                dto.codigoFuncionario(),
                dto.nome().trim(),
                dto.email().trim()
        );

        entityManager.persist(administrador);
        return toDTO(administrador);
        //Porque aqui o codigoFuncionario não é gerado automaticamente 
    }
//Procura o administrador pelo seu código. Se não encontrar, lança um erro 404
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
                administrador.getEmail()
        );
    }
}