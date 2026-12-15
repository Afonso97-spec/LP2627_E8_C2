package com.upt.lp.perdidosapi.service;

import com.upt.lp.perdidosapi.entity.Papel;

import com.upt.lp.perdidosapi.entityDTOs.SessaoDTO;

import com.upt.lp.perdidosapi.repository.AdministradorRepository;
import com.upt.lp.perdidosapi.repository.UtilizadorRepository;

import org.springframework.http.HttpStatus;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import org.springframework.web.server.ResponseStatusException;

@Service
public class AutenticacaoService {

    private final PasswordEncoder encoder;

    private final AdministradorRepository admins;

    private final UtilizadorRepository users;

    /**
     * Construtor do serviço de autenticação.
     *
     * @param encoder codificador de palavras-passe
     * @param admins repositório de administradores
     * @param users repositório de utilizadores
     */
    public AutenticacaoService(

            PasswordEncoder encoder,

            AdministradorRepository admins,

            UtilizadorRepository users) {

        this.encoder = encoder;

        this.admins = admins;

        this.users = users;
    }

    /**
     * Obtém os dados da conta autenticada.
     *
     * @return sessão atual
     */
    public static SessaoDTO atual() {

        var auth = SecurityContextHolder

                .getContext()

                .getAuthentication();

        return new SessaoDTO(

                Long.parseLong(auth.getName()),

                auth.getAuthorities()
                        .stream()
                        .anyMatch(a ->

                            a.getAuthority().equals(

                                "ROLE_"
                                + Papel.ADMINISTRADOR.name()
                            )
                        )
        );
    }

    /**
     * Verifica se o email pertence a uma conta existente.
     *
     * @param email email introduzido
     * @return true se o email já estiver registado
     */
    public boolean emailOcupado(String email) {

        return users.existsByEmailIgnoreCase(email)

                || admins.existsByEmailIgnoreCase(email);
    }

    /**
     * Valida e protege a palavra-passe.
     *
     * @param senha palavra-passe introduzida
     * @return hash da palavra-passe
     */
    public String proteger(String senha) {

        if (senha == null

                || senha.isBlank()

                || senha.length() < 12

                || senha.getBytes(

                    java.nio.charset.StandardCharsets.UTF_8

                ).length > 72) {

            throw new ResponseStatusException(

                    HttpStatus.BAD_REQUEST,

                    "Usa pelo menos 12 caracteres "
                    + "e no máximo 72 bytes UTF-8."
            );
        }

        return encoder.encode(senha);
    }
}