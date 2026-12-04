package com.upt.lp.perdidosapi.service;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.upt.lp.perdidosapi.entity.Utilizador;
import com.upt.lp.perdidosapi.entityDTOs.CriarUtilizadoresDTO;
import com.upt.lp.perdidosapi.entityDTOs.UtilizadorDTO;
import com.upt.lp.perdidosapi.mapper.UtilizadorMapper;
import com.upt.lp.perdidosapi.repository.UtilizadorRepository;
import java.util.List;

@Service
public class UtilizadorService {

    private final UtilizadorRepository utilizadorRepository;

    public UtilizadorService(UtilizadorRepository utilizadorRepository) {
        this.utilizadorRepository = utilizadorRepository;
    }
    
    /**
    * US20 - Regista um novo utilizador.
    * @param dto nome, email e palavra-passe do utilizador
    * @return utilizador criado, com o código gerado, o nome e o email
    */

    public UtilizadorDTO registarUtilizador(CriarUtilizadoresDTO dto) { //Este método valida os dados recebidos, verifica duplicados e guarda o novo utilizador
        if (dto.nome() == null || dto.nome().isBlank()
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

        Utilizador novoUtilizador = UtilizadorMapper.toEntity(dto);
        Utilizador guardado = utilizadorRepository.save(novoUtilizador);

        return UtilizadorMapper.toDTO(guardado);
    }
    
    /**
     * Consulta um utilizador pelo seu código.
     * @param código do utilizador
     * @return o utilizador encontrado em formato DTO
     */

    public UtilizadorDTO obterUtilizador(long codigo) { //Este método procura um utilizador específico pelo seu ID 
        Utilizador utilizador = utilizadorRepository.findById(codigo).orElse(null);

        if (utilizador == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Utilizador inexistente: " + codigo);
        }

        return UtilizadorMapper.toDTO(utilizador);
    }
    
    /**
     * Lista todos os utilizadores.
     * @return a lista de utilizadores em formato DTO ou uma lista vazia se não existirem utilizadores
     */
    
    public List<UtilizadorDTO> listarUtilizadores() {
        return utilizadorRepository.findAll()
                .stream()
                .map(UtilizadorMapper::toDTO)
                .toList();
    }
}