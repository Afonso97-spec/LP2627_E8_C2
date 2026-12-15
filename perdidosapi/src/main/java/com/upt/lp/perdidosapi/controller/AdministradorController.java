package com.upt.lp.perdidosapi.controller;

import java.net.URI;

import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.upt.lp.perdidosapi.entityDTOs.AdministradorDTO;
import com.upt.lp.perdidosapi.entityDTOs.CriarAdministradorDTO;
import com.upt.lp.perdidosapi.service.AdministradorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Profile("dev")
@RequestMapping("/api/administradores")
@Tag(name = "Administradores",
        description = "Administradores de teste do perfil dev.")
public class AdministradorController {

    private final AdministradorService service;

    public AdministradorController(AdministradorService service) {
        this.service = service;
    }

    @Operation(summary = "Criar administrador",
            description = "Indica código, nome, email e palavra-passe.")
    @ApiResponse(responseCode = "201",
            description = "Administrador criado.",
            headers = @Header(
                    name = "Location",
                    description = "URL do novo administrador",
                    schema = @Schema(type = "string")),
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = AdministradorDTO.class)))
    @ApiResponse(responseCode = "400",
            description = "Código, nome, email ou palavra-passe inválidos.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409",
            description = "O código de funcionário já existe.",
            content = @Content(schema = @Schema(type = "object")))
    @PostMapping
    public ResponseEntity<AdministradorDTO> criar(
            @RequestBody CriarAdministradorDTO dto) {
        AdministradorDTO criado = service.criarAdministrador(dto);

        URI localizacao = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{codigoFuncionario}")
                .buildAndExpand(criado.codigoFuncionario())
                .toUri();

        return ResponseEntity.created(localizacao).body(criado);
    }

    @Operation(summary = "Consultar administrador por código de funcionário")
    @ApiResponse(responseCode = "200",
            description = "Administrador encontrado.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "404",
            description = "Administrador inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/{codigoFuncionario}")
    public AdministradorDTO obter(
            @PathVariable("codigoFuncionario") long codigoFuncionario) {
        return service.obterAdministrador(codigoFuncionario);
    }
}