package mapper;

import entity.Categoria;
import entity.SubCategoria;
import entityDTOs.SubCategoriaDTO;

public final class SubCategoriaMapper {

    private SubCategoriaMapper() {
    }

    public static SubCategoriaDTO toDTO(SubCategoria subCategoria) {
    	
        Integer categoriaId = subCategoria.getCategoria() == null ? null : subCategoria.getCategoria().getId();
        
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
