package com.upt.lp.perdidosapi.entityDTOs;

import io.swagger.v3.oas.annotations.media.Schema;

public record SubCategoriaDTO(
        @Schema(accessMode = Schema.AccessMode.READ_ONLY)
        Long id,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "Casacos")
        String nome,

        @Schema(accessMode = Schema.AccessMode.READ_ONLY,
                description = "Categoria da subcategoria. Na criação, o ID da categoria vai no URL.")
        Long categoriaId
) {}
