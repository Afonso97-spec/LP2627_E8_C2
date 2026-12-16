package com.upt.lp.perdidosapi.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import org.springframework.security.web.csrf.CsrfToken;

import com.upt.lp.perdidosapi.entityDTOs.SessaoDTO;
import com.upt.lp.perdidosapi.service.AutenticacaoService;

@RestController
@RequestMapping("/api")
public class AutenticacaoController {

    /**
     * Obtém o token CSRF.
     *
     * @return token de proteção dos pedidos
     */
    @GetMapping("/csrf")
    public Map<String, String> csrf(CsrfToken csrf) {

        return Map.of("token", csrf.getToken());
    }

    /**
     * Consulta a sessão atual.
     *
     * @return dados da conta autenticada
     */
    @GetMapping("/sessao")
    public SessaoDTO sessao() {

        return AutenticacaoService.atual();
    }
}