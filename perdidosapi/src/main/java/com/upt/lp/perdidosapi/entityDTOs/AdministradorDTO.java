package com.upt.lp.perdidosapi.entityDTOs;

import io.swagger.v3.oas.annotations.media.Schema;

public record AdministradorDTO(
        @Schema(requiredMode = Schema.RequiredMode.REQUIRED,
                minimum = "1", example = "1002")
        Long codigoFuncionario,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "Ana Martins")
        String nome,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED,
                format = "email", example = "ana.martins@example.com")
        String email
) {}