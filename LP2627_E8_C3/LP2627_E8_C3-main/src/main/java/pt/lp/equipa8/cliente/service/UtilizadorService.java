package pt.lp.equipa8.cliente.service;

import pt.lp.equipa8.cliente.dto.CriarUtilizadorRequest;
import pt.lp.equipa8.cliente.dto.UtilizadorDTO;

/** Operações da US20 - criação de contas de utilizador. */
public class UtilizadorService {
    private final ApiService api = new ApiService();

    public UtilizadorDTO criarConta(CriarUtilizadorRequest pedido) {
        return api.post("/utilizadores", pedido, UtilizadorDTO.class);
    }
}
