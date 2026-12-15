package pt.lp.equipa8.cliente.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record UtilizadorDTO(Long codigo, String nome, String email) {
}
