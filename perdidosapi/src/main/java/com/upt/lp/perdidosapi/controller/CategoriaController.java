package com.upt.lp.perdidosapi.controller;

import java.net.URI;
import java.util.List;

import com.upt.lp.perdidosapi.entity.Categoria;
import com.upt.lp.perdidosapi.entity.SubCategoria;
import com.upt.lp.perdidosapi.entityDTOs.CategoriaDTO;
import com.upt.lp.perdidosapi.entityDTOs.SubCategoriaDTO;
import com.upt.lp.perdidosapi.mapper.CategoriaMapper;
import com.upt.lp.perdidosapi.mapper.SubCategoriaMapper;
import com.upt.lp.perdidosapi.service.CategoriaService;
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
@RequestMapping("/api/categorias")
public class CategoriaController {

    private final CategoriaService categoriaService;
    private final SubCategoriaService subCategoriaService;

    public CategoriaController(CategoriaService categoriaService, SubCategoriaService subCategoriaService) {
    	
        this.categoriaService = categoriaService;
        this.subCategoriaService = subCategoriaService;
    }

    @GetMapping
    public List<CategoriaDTO> consultarCategorias() {
    	
        return categoriaService.consultarCategorias().stream()
                .map(this::respostaCategoria)
                .toList();
    }

    @GetMapping("/{id}")
    public CategoriaDTO procurarCategoria(@PathVariable int id) { return respostaCategoria(categoriaService.procurarCategoria(id));}

    @GetMapping("/buscar")
    public CategoriaDTO procurarCategoriaPorNome(@RequestParam String nome) {
    	
        return respostaCategoria(categoriaService.procurarCategoriaPorNome(nome));
    }

    @GetMapping("/{id}/subcategorias")
    public List<SubCategoriaDTO> consultarSubCategorias(@PathVariable int id) {
    	
        return subCategoriaService.consultarSubCategorias(id).stream()
                .map(this::respostaSubCategoria)
                .toList();
    }

    @PostMapping
    public ResponseEntity<CategoriaDTO> registarCategoria(@RequestBody CategoriaDTO dados) {
    	
        Categoria categoria = categoriaService.registarCategoria(dados.nome());
        URI localizacao = URI.create("/api/categorias/" + categoria.getId());
        
        return ResponseEntity.created(localizacao).body(respostaCategoria(categoria));
    }

    @PutMapping("/{id}")
    public CategoriaDTO editarCategoria(@PathVariable int id, @RequestBody CategoriaDTO dados) {
    	
        return respostaCategoria(categoriaService.editarCategoria(id, dados.nome()));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarCategoria(@PathVariable int id) { categoriaService.eliminarCategoria(id);}

    private CategoriaDTO respostaCategoria(Categoria categoria) {
    	
        return CategoriaMapper.toDTO(categoria);
    }

    private SubCategoriaDTO respostaSubCategoria(SubCategoria subCategoria) {
    	
        return SubCategoriaMapper.toDTO(subCategoria);
    }
}