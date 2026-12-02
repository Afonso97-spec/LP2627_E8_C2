package com.upt.lp.perdidosapi.entityDTOs;

import io.swagger.v3.oas.annotations.media.Schema;

public record CategoriaDTO(
        @Schema(accessMode = Schema.AccessMode.READ_ONLY)
        Long id,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "Vestuário")
        String nome
) {}