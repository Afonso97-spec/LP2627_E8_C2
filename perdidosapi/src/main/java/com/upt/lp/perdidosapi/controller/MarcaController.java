package com.upt.lp.perdidosapi.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.upt.lp.perdidosapi.entityDTOs.MarcaDTO;
import com.upt.lp.perdidosapi.service.MarcaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/marcas")
@Tag(name = "Marcas", description = "Gestão das marcas dos objetos.")
public class MarcaController {

    private final MarcaService service;

    public MarcaController(MarcaService service) {
        this.service = service;
    }

    @Operation(summary = "Listar marcas")
    @ApiResponse(responseCode = "200", description = "Lista das marcas.",
            useReturnTypeSchema = true)
    @GetMapping
    public List<MarcaDTO> listar() {
        return service.listar();
    }

    @Operation(summary = "Consultar marca por ID")
    @ApiResponse(responseCode = "200", description = "Marca encontrada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "404", description = "Marca inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/{id}")
    public MarcaDTO obter(@PathVariable("id") long id) {
        return service.obterMarca(id);
    }

    @Operation(summary = "Criar marca",
            description = "O nome deve ser único e conter apenas letras.")
    @ApiResponse(responseCode = "201", description = "Marca criada.",
            headers = @Header(name = "Location", schema = @Schema(type = "string")),
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = MarcaDTO.class)))
    @ApiResponse(responseCode = "400", description = "Nome inválido.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "O nome já existe.",
            content = @Content(schema = @Schema(type = "object")))
    @PostMapping
    public ResponseEntity<MarcaDTO> criar(@RequestBody MarcaDTO dto) {
        MarcaDTO criada = service.criarMarca(dto);

        URI localizacao = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(criada.id())
                .toUri();

        return ResponseEntity.created(localizacao).body(criada);
    }

    @Operation(summary = "Editar marca",
            description = "Envia o novo nome da marca, apenas com letras.")
    @ApiResponse(responseCode = "200", description = "Marca atualizada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "400", description = "Nome inválido.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "404", description = "Marca inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "O nome pertence a outra marca.",
            content = @Content(schema = @Schema(type = "object")))
    @PutMapping("/{id}")
    public MarcaDTO atualizar(@PathVariable("id") long id, @RequestBody MarcaDTO dto) {
        return service.atualizarMarca(id, dto);
    }

    @Operation(summary = "Eliminar marca")
    @ApiResponse(responseCode = "204", description = "Marca eliminada.",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Marca inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "Existem registos associados à marca.",
            content = @Content(schema = @Schema(type = "object")))
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable("id") long id) {
        service.eliminarMarca(id);
        return ResponseEntity.noContent().build();
    }
}

//teste commit