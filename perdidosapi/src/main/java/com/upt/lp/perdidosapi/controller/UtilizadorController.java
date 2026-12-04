package com.upt.lp.perdidosapi.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.upt.lp.perdidosapi.entityDTOs.CriarUtilizadoresDTO;
import com.upt.lp.perdidosapi.entityDTOs.UtilizadorDTO;
import com.upt.lp.perdidosapi.service.UtilizadorService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/utilizadores")
@Tag(name = "Utilizadores", description = "Criação e consulta de utilizadores.")
public class UtilizadorController {

    private final UtilizadorService service;

    public UtilizadorController(UtilizadorService service) {
        this.service = service;
    }

    @Operation(summary = "Criar utilizador",
            description = "Indica nome, email e password. O email deve ser único.")
    @ApiResponse(responseCode = "201", description = "Utilizador criado.",
            headers = @Header(name = "Location", description = "URL do novo utilizador",
                    schema = @Schema(type = "string")),
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = UtilizadorDTO.class)))
    @ApiResponse(responseCode = "400", description = "Campos obrigatórios em falta ou email inválido.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "O email já está registado.",
            content = @Content(schema = @Schema(type = "object")))
    @PostMapping
    public ResponseEntity<UtilizadorDTO> registar(@RequestBody CriarUtilizadoresDTO dto) {
        UtilizadorDTO criado = service.registarUtilizador(dto);//manda para o service

        URI localizacao = ServletUriComponentsBuilder.fromCurrentRequestUri()// Pega no endereço exato do pedido atual
                .path("/{codigo}")
                .buildAndExpand(criado.codigo())
                .toUri();

        return ResponseEntity.created(localizacao).body(criado);
    }

    @Operation(summary = "Listar utilizadores")
    @ApiResponse(responseCode = "200", description = "Lista de utilizadores.",
            content = @Content(mediaType = "application/json",
                    array = @ArraySchema(schema = @Schema(implementation = UtilizadorDTO.class))))
    @GetMapping
    public List<UtilizadorDTO> listar() {
        return service.listarUtilizadores();
    }

    @Operation(summary = "Consultar utilizador por código")
    @ApiResponse(responseCode = "200", description = "Utilizador encontrado.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "404", description = "Utilizador inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/{codigo}")
    public UtilizadorDTO obter(@PathVariable("codigo") long codigo) {
        return service.obterUtilizador(codigo);
    }
}