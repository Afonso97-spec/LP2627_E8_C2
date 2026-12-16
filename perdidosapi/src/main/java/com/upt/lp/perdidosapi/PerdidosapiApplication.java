package com.upt.lp.perdidosapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.upt.lp.perdidosapi.repository.*;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletRequest;

import com.upt.lp.perdidosapi.service.AdministradorService;

import org.springframework.context.annotation.*;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import com.upt.lp.perdidosapi.entity.Papel;

import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.http.HttpMethod.*;

@SpringBootApplication
public class PerdidosapiApplication {

    public static void main(String[] args) {

        SpringApplication.run(
                PerdidosapiApplication.class,
                args
        );
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    /**
     * Autenticação de utilizadores e administradores.
     */
    @Bean
    UserDetailsService contas(
            UtilizadorRepository users,
            AdministradorRepository admins) {

        return login -> {

            String nome = login.strip();

            if (nome.matches("[0-9]{1,18}")) {

                var admin = admins
                        .findById(Long.parseLong(nome))
                        .orElseThrow(
                                PerdidosapiApplication::invalido
                        );

                return conta(
                        admin.getCodigoFuncionario(),
                        admin.getPasswordHash(),
                        Papel.ADMINISTRADOR.name()
                );
            }

            var utilizador =
                    users.findByEmailIgnoreCase(nome);

            var administradores =
                    admins.findTop2ByEmailIgnoreCase(nome);

            if (utilizador.isPresent()) {

                var user = utilizador.get();

                return conta(
                        user.getCodigo(),
                        user.getPasswordHash(),
                        Papel.UTILIZADOR.name()
                );
            }

            if (administradores.size() != 1) {

                throw invalido();
            }

            var admin = administradores.getFirst();

            return conta(
                    admin.getCodigoFuncionario(),
                    admin.getPasswordHash(),
                    Papel.ADMINISTRADOR.name()
            );
        };
    }

    private static UsernameNotFoundException invalido() {

        return new UsernameNotFoundException(
                "Credenciais inválidas."
        );
    }

    private static UserDetails conta(
            Long codigo,
            String hash,
            String papel) {

        if (hash == null || !hash.startsWith("$2")) {

            throw invalido();
        }

        return User.withUsername(codigo.toString())
                .password(hash)
                .roles(papel)
                .build();
    }

    private static boolean clienteLocal(
            HttpServletRequest pedido) {

        if (!pedido.getServletPath().startsWith("/api/")
                || !AdministradorService.pedidoLocal(pedido)) {

            return false;
        }

        String tipo = pedido.getContentType();

        boolean json = tipo != null
                && tipo.split(";", 2)[0]
                        .strip()
                        .equalsIgnoreCase("application/json");

        return json || "postman".equals(
                pedido.getHeader("X-Cliente-Local")
        );
    }

    @Bean
    SecurityFilterChain regras(HttpSecurity http)
            throws Exception {

        String[] catalogo = {

                "/api/categorias/**",
                "/api/subcategorias/**",
                "/api/marcas/**"
        };

        return http

                .csrf(csrf ->
                        csrf.ignoringRequestMatchers(
                                PerdidosapiApplication::clienteLocal
                        )
                )

                .authorizeHttpRequests(a -> a

                        .dispatcherTypeMatchers(
                                DispatcherType.ERROR
                        ).permitAll()

                        .requestMatchers(
                                GET,
                                "/api/csrf",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**"
                        ).permitAll()

                        .requestMatchers(
                                POST,
                                "/api/utilizadores"
                        ).permitAll()

                        .requestMatchers(
                                POST,
                                "/api/administradores"
                        ).permitAll()

                        .requestMatchers(
                                GET,
                                "/api/sessao"
                        ).authenticated()

                        .requestMatchers(
                                GET,
                                catalogo
                        ).authenticated()

                        .requestMatchers(catalogo)
                        .hasRole(Papel.ADMINISTRADOR.name())

                        .requestMatchers(
                                "/api/administradores/**",
                                "/api/utilizadores/**",
                                "/api/registos/historico"
                        )
                        .hasRole(Papel.ADMINISTRADOR.name())

                        .requestMatchers(
                                DELETE,
                                "/api/registos/**"
                        )
                        .hasRole(Papel.ADMINISTRADOR.name())

                        // Editar e recuperar registos

                        .requestMatchers(
                                PUT,
                                "/api/registos/*",
                                "/api/registos/*/recuperado"
                        )
                        .hasRole(Papel.UTILIZADOR.name())

                        .requestMatchers(
                                GET,
                                "/api/registos",
                                "/api/registos/*"
                        ).authenticated()

                        .requestMatchers(
                                POST,
                                "/api/registos"
                        ).authenticated()

                        .anyRequest().denyAll()
                )

                .requestCache(c -> c.disable())

                .exceptionHandling(e ->
                        e.authenticationEntryPoint(
                                (req, res, ex) ->
                                        res.setStatus(401)
                        )
                )

                .formLogin(f -> f

                        .loginProcessingUrl("/api/login")

                        .successHandler(
                                (req, res, auth) ->
                                        res.setStatus(204)
                        )

                        .failureHandler(
                                (req, res, ex) ->
                                        res.setStatus(401)
                        )

                        .permitAll()
                )

                .logout(l -> l

                        .logoutUrl("/api/logout")

                        .invalidateHttpSession(true)

                        .deleteCookies("JSESSIONID")

                        .logoutSuccessHandler(
                                (req, res, auth) ->
                                        res.setStatus(204)
                        )
                )

                .build();
    }
}