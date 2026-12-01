
package com.upt.lp.perdidosapi.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.upt.lp.perdidosapi.entity.Categoria;
import com.upt.lp.perdidosapi.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
    	
        this.categoriaRepository = categoriaRepository;
    }

    /**
     * Procura uma categoria pelo identificador
     * @param id
     * @return a categoria encontrada ou resposta se não existir.
     */
    public Categoria procurarCategoria(int id) {
    	
        return categoriaRepository.findAll().stream()
                .filter(categoria -> categoria.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoria não encontrada"));
    }

    /**
     * Procura uma categoria pelo nome
     * @param id
     * @return a categoria encontrada ou resposta se não existir.
     */
    public Categoria procurarCategoriaPorNome(String nome) {
        validarNome(nome, "categoria");
        String nomeNormalizado = nome.trim();

        return categoriaRepository.findAll().stream()
                .filter(categoria -> categoria.getNome().equalsIgnoreCase(nomeNormalizado))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoria não encontrada"));
    }

    /**
     * Verifica se existe uma categoria pelo id
     * @param id
     * @return verdadeiro ou falso
     */
    public boolean existeCategoria(int id) {
    	
        return categoriaRepository.findAll().stream()
                .anyMatch(categoria -> categoria.getId() == id);
        
    }

    /** 
     * US18 - Consulta as categorias.
     */
    public List<Categoria> consultarCategorias() { return categoriaRepository.findAll(); }

    /** 
     * US04 - Regista uma categoria de objetos. 
     * @param nome
     * @return a categoria ja salva ou mensagem de resposta de invalidação
     */
    public Categoria registarCategoria(String nome) {
    	
        validarNome(nome, "categoria");
        String nomeNormalizado = nome.trim();

        boolean existe = categoriaRepository.findAll().stream()
                .anyMatch(categoria -> categoria.getNome().equalsIgnoreCase(nomeNormalizado));
        
        if (existe) {
        	
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Já existe uma categoria com esse nome");
        }

        return categoriaRepository.save(new Categoria(nomeNormalizado));
    }

    /** 
     * US09 - Edita uma categoria de objetos.
     * @param id
     * @param novoNome
     * @return a categoria ja editada ou mensagem de resposta de erro
     */
    public Categoria editarCategoria(int id, String novoNome) {
    	
        validarNome(novoNome, "categoria");
        Categoria categoria = procurarCategoria(id);
        String nomeNormalizado = novoNome.trim();

        boolean nomeEmUso = categoriaRepository.findAll().stream()
                .anyMatch(outra -> outra.getId() != id
                        && outra.getNome().equalsIgnoreCase(nomeNormalizado));
        
        if (nomeEmUso) {
        	
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Já existe uma categoria com esse nome");
        }

        categoria.setNome(nomeNormalizado);
        return categoriaRepository.save(categoria);
    }

    /**
     * US10 - Elimina uma categoria de objetos.
     * @param id
     * @return deleta a categoria ou mensagem de reposta de erro
     */
    public void eliminarCategoria(int id) {
    	
        Categoria categoria = procurarCategoria(id);

        if (!categoria.getSubCategorias().isEmpty() || !categoria.getRegistos().isEmpty()) {
        	
            throw new ResponseStatusException(HttpStatus.CONFLICT,
            		"A categoria possui subcategorias ou registos associados");
        }

        categoriaRepository.delete(categoria);
    }

    /**
     * Valida o nome
     * @param nome
     * @return se o nome for nulo ou branco, mensagem de erro.
     */
    private void validarNome(String nome, String tipo) {
    	
        if (nome == null || nome.isBlank()) {
        	
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "O nome da " + tipo + " é obrigatório");
        }
    }
}