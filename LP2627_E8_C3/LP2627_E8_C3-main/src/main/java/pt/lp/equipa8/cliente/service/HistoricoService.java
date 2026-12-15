package pt.lp.equipa8.cliente.service;

import pt.lp.equipa8.cliente.dto.HistoricoRegistosDTO;

/** Consulta o histórico ordenado pela API da Componente 2. */
public class HistoricoService {
    private final ApiService api = new ApiService();

    public HistoricoRegistosDTO consultar() {
        return api.get("/registos/historico", HistoricoRegistosDTO.class);
    }
}
