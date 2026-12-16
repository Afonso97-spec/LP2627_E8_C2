package com.upt.lp.perdidosapi.controller;

import java.util.Map;

import org.springframework.security.web.csrf.CsrfToken;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.upt.lp.perdidosapi.service.AutenticacaoService;
import com.upt.lp.perdidosapi.service.UtilizadorService;

@RestController
@RequestMapping("/api")
public class AutenticacaoController {

    private final UtilizadorService utilizadores;

    public AutenticacaoController(
            UtilizadorService utilizadores) {

        this.utilizadores = utilizadores;
    }

    /**
     * Obtém o token CSRF.
     */
    @GetMapping("/csrf")
    public Map<String, String> csrf(CsrfToken csrf) {

        return Map.of(
                "token",
                csrf.getToken()
        );
    }

    /**
     * Dados da sessão autenticada.
     */
    public record PerfilSessao(
            long codigo,
            boolean administrador,
            String nome,
            String email
    ) {}

    /**
     * Consulta os dados da conta autenticada.
     */
    @GetMapping("/sessao")
    public PerfilSessao sessao() {

        var conta = AutenticacaoService.atual();

        // Mantém a apresentação atual do administrador

        if (conta.administrador()) {

            return new PerfilSessao(
                    conta.codigo(),
                    true,
                    null,
                    null
            );
        }

        // Obtém os dados do próprio utilizador

        var pessoa = utilizadores.obterUtilizador(
                conta.codigo()
        );

        return new PerfilSessao(
                conta.codigo(),
                false,
                pessoa.nome(),
                pessoa.email()
        );
    }
}
//