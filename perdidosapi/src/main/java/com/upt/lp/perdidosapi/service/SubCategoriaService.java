package com.upt.lp.perdidosapi.service;

import java.util.Comparator;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.upt.lp.perdidosapi.entity.Categoria;
import com.upt.lp.perdidosapi.entity.SubCategoria;
import com.upt.lp.perdidosapi.repository.CategoriaRepository;
import com.upt.lp.perdidosapi.repository.SubcategoriaRepository;

@Service
public class SubCategoriaService {

    private final SubcategoriaRepository subcategoriaRepository;
    private final CategoriaRepository categoriaRepository;

    public SubCategoriaService(SubcategoriaRepository subcategoriaRepository,CategoriaRepository categoriaRepository) {
    	
        this.subcategoriaRepository = subcategoriaRepository;
        this.categoriaRepository = categoriaRepository;
    }

    /** 
     * US19 - Consulta as subcategorias de uma categoria. 
     * @param categoria
     * @returnas as subcategorias presentes em alguma categoria.
     */
    @Transactional(readOnly = true)
    public List<SubCategoria> consultarSubCategorias(long idCategoria) {
    	
        Categoria categoria = procurarCategoria(idCategoria);

        return categoria.getSubCategorias().stream()
                .sorted(Comparator.comparing(SubCategoria::getNome,
                        String.CASE_INSENSITIVE_ORDER))
                .toList();
    }

    /** 
     * Procura uma subcategoria pelo identificador.
     * @param id
     * @return subcategoria encontrada ou mensagem de erro.
     */
    public SubCategoria procurarSubCategoria(long id) {
    	
        return subcategoriaRepository.findAll().stream()
                .filter(subcategoria -> subcategoria.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Subcategoria não encontrada"));
    }
    
    /** 
     * Procura uma subcategoria pelo nome.
     * @param id
     * @return subcategoria encontrada ou mensagem de erro.
     */
    public SubCategoria procurarSubCategoriaPorNome(String nome) {
    	
        validarNome(nome, "subcategoria");
        String nomeNormalizado = nome.trim();

        return subcategoriaRepository.findAll().stream()
                .filter(subcategoria -> subcategoria.getNome().equalsIgnoreCase(nomeNormalizado))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "subcategoria não encontrada"));
    }
    
    /** 
     * US14 - Regista uma subcategoria dentro de uma categoria. 
     * @param categoria
     * @param nome
     * @return regista a nova subcategoria ou mensagem de erro
     */
    public SubCategoria registarSubCategoria(long idCategoria, String nome) {
    	
        validarNome(nome, "subcategoria");
        Categoria categoria = procurarCategoria(idCategoria);
        String nomeNormalizado = nome.trim();

        boolean existe = subcategoriaRepository.findAll().stream()
                .anyMatch(subcategoria -> subcategoria.getNome().equalsIgnoreCase(nomeNormalizado));
        
        if (existe) {
        	
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Já existe uma subcategoria com esse nome");
        }

        SubCategoria subcategoria = new SubCategoria(nomeNormalizado);
        categoria.adicionarSubCategoria(subcategoria);
        
        return subcategoriaRepository.save(subcategoria);
    }

    /**
     * US13 - Edita o nome de uma subcategoria existente. 
     * @param idCategoria
     * @param idSubcategoria
     * @param novoNome
     * @return a categoria ja editada ou mensagem de erro
     */
    public SubCategoria editarSubCategoria(long idCategoria, long idSubcategoria, String novoNome) {
    	
        validarNome(novoNome, "subcategoria");
        SubCategoria subcategoria = procurarSubCategoria(idSubcategoria);
        
        validarPertencimento(subcategoria, idCategoria);
        String nomeNormalizado = novoNome.trim();

        boolean nomeEmUso = subcategoriaRepository.findAll().stream()
                .anyMatch(outra -> outra.getId() != idSubcategoria
                        && outra.getNome().equalsIgnoreCase(nomeNormalizado));
        
        if (nomeEmUso) {
        	
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Já existe uma subcategoria com esse nome");
        }

        subcategoria.setNome(nomeNormalizado);
        return subcategoriaRepository.save(subcategoria);
    }

    /** 
     * US12 - Elimina uma subcategoria existente.
     * @param id
     * @return elimina a subcategoria ou mensagem de erro
     */
    public void eliminarSubCategoria(long idCategoria, long idSubcategoria) {
    	
        SubCategoria subcategoria = procurarSubCategoria(idSubcategoria);
        validarPertencimento(subcategoria, idCategoria);

        if (!subcategoria.getRegistos().isEmpty()) {
        	
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A subcategoria possui registos associados");
        }

        subcategoriaRepository.delete(subcategoria);
    }
    
    /**
     * Metodo para procurar uma categoira pelo identificador
     * @param id
     * @return a categoria encontrada ou mensagem de erro
     */
    private Categoria procurarCategoria(long id) {
    	
        return categoriaRepository.findAll().stream()
                .filter(categoria -> categoria.getId() == id)
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Categoria não encontrada"));
    }

    /**
     * Metodo para validar se a subcategoria pertence a alguma categoria e responde com uma mensagem de erro.
     * @param subcategoria
     * @param idCategoria
     */
    private void validarPertencimento(SubCategoria subcategoria, long idCategoria) {
    	
        if (subcategoria.getCategoria() == null || subcategoria.getCategoria().getId() != idCategoria) {
        	
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "A subcategoria não pertence à categoria indicada");
        }
    }

    /**
     * Valida o nome
     * @param nome
     * @return mensagem de erro caso o nome seja incorreto
     */
    private void validarNome(String nome, String tipo) {
    	
        if (nome == null || nome.isBlank()) {
        	
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "O nome da " + tipo + " é obrigatório");
        }
    }
}
