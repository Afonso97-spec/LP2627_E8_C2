package com.upt.lp.perdidosapi.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.upt.lp.perdidosapi.entity.SubCategoria;
import com.upt.lp.perdidosapi.entityDTOs.SubCategoriaDTO;
import com.upt.lp.perdidosapi.mapper.SubCategoriaMapper;
import com.upt.lp.perdidosapi.service.SubCategoriaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/subcategorias")
@Tag(name = "Subcategorias", description = "Gestão das subcategorias de cada categoria.")
public class SubCategoriaController {

    private final SubCategoriaService service;

    public SubCategoriaController(SubCategoriaService service) {
        this.service = service;
    }

    @Operation(summary = "Listar subcategorias por categoria")
    @ApiResponse(responseCode = "200", description = "Subcategorias da categoria indicada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "404", description = "Categoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/categoria/{idCategoria}")
    public List<SubCategoriaDTO> consultarPorCategoria(
            @PathVariable("idCategoria") long idCategoria) {
        return service.consultarSubCategorias(idCategoria)
                .stream()
                .map(SubCategoriaMapper::toDTO)
                .toList();
    }

    @Operation(summary = "Consultar subcategoria por ID")
    @ApiResponse(responseCode = "200", description = "Subcategoria encontrada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "404", description = "Subcategoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/{id}")
    public SubCategoriaDTO procurar(@PathVariable("id") long id) {
        return SubCategoriaMapper.toDTO(service.procurarSubCategoria(id));
    }

    @Operation(summary = "Procurar subcategoria por nome")
    @ApiResponse(responseCode = "200", description = "Subcategoria encontrada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "400", description = "O nome é obrigatório.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "404", description = "Subcategoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/buscar")
    public SubCategoriaDTO procurarSubCategoriaPorNome(@RequestParam("nome") String nome) {
        return SubCategoriaMapper.toDTO(service.procurarSubCategoriaPorNome(nome));
    }

    @Operation(summary = "Criar subcategoria numa categoria",
            description = "A categoria indicada no URL tem de existir. Envia o nome no corpo.")
    @ApiResponse(responseCode = "201", description = "Subcategoria criada.",
            headers = @Header(name = "Location", schema = @Schema(type = "string")),
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = SubCategoriaDTO.class)))
    @ApiResponse(responseCode = "400", description = "O nome é obrigatório.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "404", description = "Categoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "Já existe uma subcategoria com esse nome.",
            content = @Content(schema = @Schema(type = "object")))
    @PostMapping("/categoria/{idCategoria}")
    public ResponseEntity<SubCategoriaDTO> registar(
            @PathVariable("idCategoria") long idCategoria,
            @RequestBody SubCategoriaDTO dados) {
        SubCategoria criada = service.registarSubCategoria(idCategoria, dados.nome());
        URI localizacao = URI.create("/api/subcategorias/" + criada.getId());

        return ResponseEntity.created(localizacao).body(SubCategoriaMapper.toDTO(criada));
    }

    @Operation(summary = "Editar subcategoria")
    @ApiResponse(responseCode = "200", description = "Subcategoria atualizada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "400", description = "O nome é obrigatório.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "404", description = "Categoria ou subcategoria não encontrada nessa associação.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "O nome pertence a outra subcategoria.",
            content = @Content(schema = @Schema(type = "object")))
    @PutMapping("/{idSubcategoria}/categoria/{idCategoria}")
    public SubCategoriaDTO editar(
            @PathVariable("idSubcategoria") long idSubcategoria,
            @PathVariable("idCategoria") long idCategoria,
            @RequestBody SubCategoriaDTO dados) {
        return SubCategoriaMapper.toDTO(
                service.editarSubCategoria(idCategoria, idSubcategoria, dados.nome()));
    }

    @Operation(summary = "Eliminar subcategoria")
    @ApiResponse(responseCode = "204", description = "Subcategoria eliminada.",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Categoria ou subcategoria não encontrada nessa associação.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "A subcategoria tem registos associados.",
            content = @Content(schema = @Schema(type = "object")))
    @DeleteMapping("/{idSubcategoria}/categoria/{idCategoria}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(
            @PathVariable("idSubcategoria") long idSubcategoria,
            @PathVariable("idCategoria") long idCategoria) {
        service.eliminarSubCategoria(idCategoria, idSubcategoria);
    }
}
