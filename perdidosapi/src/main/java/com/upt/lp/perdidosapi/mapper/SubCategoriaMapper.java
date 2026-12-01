package com.upt.lp.perdidosapi.mapper;

import com.upt.lp.perdidosapi.entity.Categoria;
import com.upt.lp.perdidosapi.entity.SubCategoria;
import com.upt.lp.perdidosapi.entityDTOs.SubCategoriaDTO;

public final class SubCategoriaMapper {

    private SubCategoriaMapper() {
    }

    public static SubCategoriaDTO toDTO(SubCategoria subCategoria) {
    	
        Long categoriaId = subCategoria.getCategoria() == null
                ? null : subCategoria.getCategoria().getId();
        
        return new SubCategoriaDTO(subCategoria.getId(),subCategoria.getNome(), categoriaId);
    }

    public static SubCategoria toEntity(SubCategoriaDTO dto, Categoria categoria) {
    	
        SubCategoria subCategoria = new SubCategoria(dto.nome());
        subCategoria.setCategoria(categoria);
        
        return subCategoria;
    }

    public static void atualizarCampos(SubCategoriaDTO dto, SubCategoria subCategoria) {
    	
        subCategoria.setNome(dto.nome());
    }
}
