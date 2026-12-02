package com.upt.lp.perdidosapi.entityDTOs;

public record AdministradorDTO(
        Long codigoFuncionario,
        String nome,
        String email
) {}