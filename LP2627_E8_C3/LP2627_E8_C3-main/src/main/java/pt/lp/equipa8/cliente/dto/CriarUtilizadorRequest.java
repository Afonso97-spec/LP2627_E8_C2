package pt.lp.equipa8.cliente.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record CriarUtilizadorRequest(String nome, String email, String password) {
}
