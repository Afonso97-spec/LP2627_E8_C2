package com.upt.lp.perdidosapi.controller;

import java.net.URI;
import java.util.List;

import com.upt.lp.perdidosapi.entity.SubCategoria;
import com.upt.lp.perdidosapi.entityDTOs.SubCategoriaDTO;
import com.upt.lp.perdidosapi.mapper.SubCategoriaMapper;
import com.upt.lp.perdidosapi.service.SubCategoriaService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/subcategorias")
public class SubCategoriaController {

    private final SubCategoriaService subCategoriaService;

    public SubCategoriaController(SubCategoriaService subCategoriaService) {
        this.subCategoriaService = subCategoriaService;
    }

    @GetMapping("/categoria/{idCategoria}")
    public List<SubCategoriaDTO> consultarPorCategoria(@PathVariable long idCategoria) {
    	
        return subCategoriaService.consultarSubCategorias(idCategoria).stream()
                .map(this::resposta)
                .toList();
    }

    @GetMapping("/{id}")
    public SubCategoriaDTO procurar(@PathVariable long id) { return resposta(subCategoriaService.procurarSubCategoria(id)); }
    
    @GetMapping("/buscar")
    public SubCategoriaDTO procurarSubCategoriaPorNome(@RequestParam String nome) {
    	
        return resposta(subCategoriaService.procurarSubCategoriaPorNome(nome));
    }

    @PostMapping("/categoria/{idCategoria}")
    public ResponseEntity<SubCategoriaDTO> registar(@PathVariable long idCategoria, @RequestBody SubCategoriaDTO dados) {
    	
        SubCategoria subCategoria = subCategoriaService.registarSubCategoria(idCategoria, dados.nome());
        URI localizacao = URI.create("/api/subcategorias/" + subCategoria.getId());
        
        return ResponseEntity.created(localizacao).body(resposta(subCategoria));
    }

    @PutMapping("/{idSubcategoria}/categoria/{idCategoria}")
    public SubCategoriaDTO editar(@PathVariable long idSubcategoria, @PathVariable long idCategoria,
    		                      @RequestBody SubCategoriaDTO dados) {
    	
        return resposta(subCategoriaService.editarSubCategoria(idCategoria, idSubcategoria, dados.nome()));
    }

    @DeleteMapping("/{idSubcategoria}/categoria/{idCategoria}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable long idSubcategoria, @PathVariable long idCategoria) {
    	
        subCategoriaService.eliminarSubCategoria(idCategoria, idSubcategoria);
    }

    private SubCategoriaDTO resposta(SubCategoria subCategoria) {
    	
        return SubCategoriaMapper.toDTO(subCategoria);
    }
}
