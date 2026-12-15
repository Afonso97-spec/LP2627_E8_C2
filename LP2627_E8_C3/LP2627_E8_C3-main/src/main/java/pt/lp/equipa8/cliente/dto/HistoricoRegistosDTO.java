package pt.lp.equipa8.cliente.dto;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record HistoricoRegistosDTO(String mensagem, List<RegistoDTO> registos) {
}
