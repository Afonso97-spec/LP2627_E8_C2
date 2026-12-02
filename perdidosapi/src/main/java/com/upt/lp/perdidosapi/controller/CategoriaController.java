package com.upt.lp.perdidosapi.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.upt.lp.perdidosapi.entity.Categoria;
import com.upt.lp.perdidosapi.entityDTOs.CategoriaDTO;
import com.upt.lp.perdidosapi.entityDTOs.SubCategoriaDTO;
import com.upt.lp.perdidosapi.mapper.CategoriaMapper;
import com.upt.lp.perdidosapi.mapper.SubCategoriaMapper;
import com.upt.lp.perdidosapi.service.CategoriaService;
import com.upt.lp.perdidosapi.service.SubCategoriaService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.headers.Header;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/categorias")
@Tag(name = "Categorias", description = "Gestão das categorias dos objetos.")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final SubCategoriaService subCategoriaService;

    public CategoriaController(CategoriaService categoriaService,
                               SubCategoriaService subCategoriaService) {
        this.categoriaService = categoriaService;
        this.subCategoriaService = subCategoriaService;
    }

    @Operation(summary = "Listar categorias")
    @ApiResponse(responseCode = "200", description = "Lista das categorias.",
            useReturnTypeSchema = true)
    @GetMapping
    public List<CategoriaDTO> consultarCategorias() {
        return categoriaService.consultarCategorias()
                .stream()
                .map(CategoriaMapper::toDTO)
                .toList();
    }

    @Operation(summary = "Consultar categoria por ID")
    @ApiResponse(responseCode = "200", description = "Categoria encontrada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "404", description = "Categoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/{id}")
    public CategoriaDTO procurarCategoria(@PathVariable("id") int id) {
        return CategoriaMapper.toDTO(categoriaService.procurarCategoria(id));
    }

    @Operation(summary = "Procurar categoria por nome")
    @ApiResponse(responseCode = "200", description = "Categoria encontrada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "400", description = "O nome é obrigatório.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "404", description = "Categoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/buscar")
    public CategoriaDTO procurarCategoriaPorNome(@RequestParam("nome") String nome) {
        return CategoriaMapper.toDTO(categoriaService.procurarCategoriaPorNome(nome));
    }

    @Operation(summary = "Listar as subcategorias de uma categoria")
    @ApiResponse(responseCode = "200", description = "Subcategorias da categoria indicada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "404", description = "Categoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @GetMapping("/{id}/subcategorias")
    public List<SubCategoriaDTO> consultarSubCategorias(@PathVariable("id") int id) {
        return subCategoriaService.consultarSubCategorias(id)
                .stream()
                .map(SubCategoriaMapper::toDTO)
                .toList();
    }

    @Operation(summary = "Criar categoria", description = "Indica um nome único.")
    @ApiResponse(responseCode = "201", description = "Categoria criada.",
            headers = @Header(name = "Location", schema = @Schema(type = "string")),
            content = @Content(mediaType = "application/json",
                    schema = @Schema(implementation = CategoriaDTO.class)))
    @ApiResponse(responseCode = "400", description = "O nome é obrigatório.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "O nome já existe.",
            content = @Content(schema = @Schema(type = "object")))
    @PostMapping
    public ResponseEntity<CategoriaDTO> registarCategoria(@RequestBody CategoriaDTO dados) {
        Categoria categoria = categoriaService.registarCategoria(dados.nome());
        URI localizacao = URI.create("/api/categorias/" + categoria.getId());

        return ResponseEntity.created(localizacao).body(CategoriaMapper.toDTO(categoria));
    }

    @Operation(summary = "Editar categoria", description = "Atualiza o nome da categoria.")
    @ApiResponse(responseCode = "200", description = "Categoria atualizada.",
            useReturnTypeSchema = true)
    @ApiResponse(responseCode = "400", description = "O nome é obrigatório.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "404", description = "Categoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "O nome pertence a outra categoria.",
            content = @Content(schema = @Schema(type = "object")))
    @PutMapping("/{id}")
    public CategoriaDTO editarCategoria(@PathVariable("id") int id,
                                        @RequestBody CategoriaDTO dados) {
        return CategoriaMapper.toDTO(categoriaService.editarCategoria(id, dados.nome()));
    }

    @Operation(summary = "Eliminar categoria")
    @ApiResponse(responseCode = "204", description = "Categoria eliminada.",
            content = @Content)
    @ApiResponse(responseCode = "404", description = "Categoria inexistente.",
            content = @Content(schema = @Schema(type = "object")))
    @ApiResponse(responseCode = "409", description = "Existem subcategorias ou registos associados.",
            content = @Content(schema = @Schema(type = "object")))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarCategoria(@PathVariable("id") int id) {
        categoriaService.eliminarCategoria(id);
    }
}