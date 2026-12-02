package com.upt.lp.perdidosapi.entityDTOs;

import java.util.List;

import io.swagger.v3.oas.annotations.media.Schema;

public record HistoricoRegistosDTO(
        @Schema(description = "Mensagem apresentada quando não existem ocorrências.")
        String mensagem,

        @Schema(description = "Registos ordenados por data e hora decrescentes.")
        List<RegistoDTO> registos
) {}