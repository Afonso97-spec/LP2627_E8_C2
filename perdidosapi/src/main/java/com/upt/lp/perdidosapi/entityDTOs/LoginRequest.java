package com.upt.lp.perdidosapi.entityDTOs;

public record LoginRequest(
        String email,
        String password
) {
}