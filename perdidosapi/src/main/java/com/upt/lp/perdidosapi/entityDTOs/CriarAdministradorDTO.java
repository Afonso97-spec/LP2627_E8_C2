package com.upt.lp.perdidosapi.entityDTOs;

import io.swagger.v3.oas.annotations.media.Schema;

public record CriarAdministradorDTO(

        Long codigoFuncionario,

        String nome,

        String email,

        @Schema(accessMode = Schema.AccessMode.WRITE_ONLY)
        String password

) {}