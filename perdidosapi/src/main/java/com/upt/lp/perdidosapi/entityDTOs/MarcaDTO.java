package com.upt.lp.perdidosapi.entityDTOs;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

public record MarcaDTO(
        @Schema(accessMode = Schema.AccessMode.READ_ONLY)
        Long id,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED,
                description = "Nome único, apenas com letras.", example = "Adidas")
        String nome,

        @Schema(accessMode = Schema.AccessMode.READ_ONLY,
                description = "IDs dos registos associados à marca.")
        List<Long> registoIds
) {}