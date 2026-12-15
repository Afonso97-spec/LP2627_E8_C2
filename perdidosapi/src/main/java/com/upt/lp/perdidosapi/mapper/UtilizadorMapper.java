package com.upt.lp.perdidosapi.mapper;

import com.upt.lp.perdidosapi.entity.Utilizador;
import com.upt.lp.perdidosapi.entityDTOs.CriarUtilizadoresDTO;
import com.upt.lp.perdidosapi.entityDTOs.UtilizadorDTO;

public class UtilizadorMapper {

    private UtilizadorMapper() {
    }

    public static Utilizador toEntity(
            CriarUtilizadoresDTO dto,
            String passwordHash) {
        return new Utilizador(
                dto.nome().trim(),
                dto.email().trim(),
                passwordHash);
    }

    public static UtilizadorDTO toDTO(Utilizador utilizador) {
        return new UtilizadorDTO(
                utilizador.getCodigo(),
                utilizador.getNome(),
                utilizador.getEmail());
    }
}