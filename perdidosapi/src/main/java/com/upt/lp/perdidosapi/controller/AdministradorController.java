package com.upt.lp.perdidosapi.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.upt.lp.perdidosapi.entityDTOs.AdministradorDTO;
import com.upt.lp.perdidosapi.entityDTOs.CriarAdministradorDTO;
import com.upt.lp.perdidosapi.service.AdministradorService;

import jakarta.servlet.http.HttpServletRequest;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/administradores")
@Tag(
        name = "Administradores",
        description = "Criação inicial e gestão de administradores."
)
public class AdministradorController {

    private final AdministradorService service;

    /**
     * Construtor do controller de administradores.
     * @param service serviço de administradores
     */
    public AdministradorController(
            AdministradorService service) {

        this.service = service;
    }

    /**
     * Cria um administrador.
     * @param dto dados do administrador
     * @param pedido pedido HTTP recebido
     * @return administrador criado
     */
    @Operation(
            summary = "Criar administrador",
            description = "Primeira conta local. As restantes exigem uma sessão de administrador."
    )

    @ApiResponse(
            responseCode = "201",
            description = "Administrador criado.",
            headers = @Header(
                    name = "Location",
                    description = "URL do novo administrador",
                    schema = @Schema(type = "string")
            ),
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(
                            implementation = AdministradorDTO.class)
            )
    )

    @ApiResponse(
            responseCode = "400",
            description = "Dados inválidos.",
            content = @Content(
                    schema = @Schema(type = "object"))
    )

    @ApiResponse(
            responseCode = "403",
            description = "Acesso sem permissão."
    )

    @ApiResponse(
            responseCode = "409",
            description = "Código ou email já registado.",
            content = @Content(
                    schema = @Schema(type = "object"))
    )

    @PostMapping
    public ResponseEntity<AdministradorDTO> criar(
            @RequestBody CriarAdministradorDTO dto,
            HttpServletRequest pedido) {

        AdministradorDTO criado =
                service.criarAdministrador(dto, pedido);

        URI localizacao = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{codigoFuncionario}")
                .buildAndExpand(criado.codigoFuncionario())
                .toUri();

        return ResponseEntity
                .created(localizacao)
                .body(criado);
    }

    /**
     * Consulta um administrador pelo código de funcionário.
     * @param codigoFuncionario código do funcionário
     * @return administrador encontrado
     */
    @Operation(
            summary = "Consultar administrador por código de funcionário"
    )

    @ApiResponse(
            responseCode = "200",
            description = "Administrador encontrado.",
            useReturnTypeSchema = true
    )

    @ApiResponse(
            responseCode = "404",
            description = "Administrador inexistente.",
            content = @Content(
                    schema = @Schema(type = "object"))
    )

    @GetMapping("/{codigoFuncionario}")
    public AdministradorDTO obter(
            @PathVariable("codigoFuncionario")
            long codigoFuncionario) {

        return service.obterAdministrador(codigoFuncionario);
    }
}