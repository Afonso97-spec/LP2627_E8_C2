package com.upt.lp.perdidosapi.entityDTOs;

public record CriarAdministradorDTO(
        Long codigoFuncionario,
        String nome,
        String email,
        String password
) {
}