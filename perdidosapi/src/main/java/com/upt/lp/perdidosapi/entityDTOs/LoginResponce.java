package com.upt.lp.perdidosapi.entityDTOs;

import com.upt.lp.perdidosapi.entity.Papel;

public record LoginResponce(
        String accessToken,
        String tokenType,
        Long utilizadorId,
        Long codigoFuncionario,
        String nome,
        String email,
        Papel papel
) {
}