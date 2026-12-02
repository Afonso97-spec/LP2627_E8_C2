package com.upt.lp.perdidosapi.entityDTOs;

import java.time.LocalDate;
import java.time.LocalTime;

import com.upt.lp.perdidosapi.entity.Estado;
import io.swagger.v3.oas.annotations.media.Schema;

public record RegistoDTO(
        @Schema(accessMode = Schema.AccessMode.READ_ONLY)
        Long id,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED,
                description = "Código de um utilizador existente.", example = "1")
        Long utilizadorId,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "Casaco azul")
        String titulo,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED,
                example = "Casaco perdido na biblioteca.")
        String descricao,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED,
                description = "ID de uma categoria existente.", example = "2")
        Long categoriaId,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED,
                description = "ID de uma subcategoria que pertence à categoria indicada.",
                example = "3")
        Long subcategoriaId,

        @Schema(description = "ID de uma marca existente, se conhecida.")
        Long marcaId,

        @Schema(example = "Biblioteca")
        String local,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "2026-12-01")
        LocalDate data,

        @Schema(example = "14:30:00")
        LocalTime hora,

        @Schema(requiredMode = Schema.RequiredMode.REQUIRED, example = "PERDIDO")
        Estado estado
) {}