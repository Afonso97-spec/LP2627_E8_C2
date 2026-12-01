package com.upt.lp.perdidosapi.mapper;

import com.upt.lp.perdidosapi.entity.Categoria;
import com.upt.lp.perdidosapi.entityDTOs.CategoriaDTO;

public final class CategoriaMapper {

    private CategoriaMapper() {
    }

    public static CategoriaDTO toDTO(Categoria categoria) {
    	
        return new CategoriaDTO(categoria.getId(), categoria.getNome());
    }

    public static Categoria toEntity(CategoriaDTO dto) {
    	
        return new Categoria(dto.nome());
    }

    public static void atualizarCampos(CategoriaDTO dto, Categoria categoria) {
    	
        categoria.setNome(dto.nome());
    }
}
