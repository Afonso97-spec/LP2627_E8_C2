package com.upt.lp.perdidosapi.entityDTOs;

import io.swagger.v3.oas.annotations.media.Schema;

public record CriarUtilizadoresDTO(
        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "Ana Silva")
        String nome,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "ana@example.com")
        String email,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED,
                accessMode = Schema.AccessMode.WRITE_ONLY)
        String password
) {}