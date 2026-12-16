package com.upt.lp.perdidosapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.upt.lp.perdidosapi.repository.*;
import com.upt.lp.perdidosapi.service.AdministradorService;
import com.upt.lp.perdidosapi.entity.Papel;

import jakarta.servlet.DispatcherType;
import jakarta.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.http.HttpMethod.*;

@SpringBootApplication
public class PerdidosapiApplication {

    public static void main(String[] args) {

        SpringApplication.run(PerdidosapiApplication.class, args);
    }

    /**
     * Configura a proteção das palavras-passe.
     * @return codificador de palavras-passe
     */
    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    /**
     * Procura a conta correspondente aos dados de login.
     * @param users repositório de utilizadores
     * @param admins repositório de administradores
     * @return serviço de autenticação das contas
     */
    @Bean
    UserDetailsService contas(
            UtilizadorRepository users,
            AdministradorRepository admins) {

        return login -> {

            String nome = login.strip();

            // Login do administrador pelo código de funcionário
            if (nome.matches("[0-9]{1,18}")) {

                var admin = admins.findById(Long.parseLong(nome))
                        .orElseThrow(PerdidosapiApplication::invalido);

                return conta(
                        admin.getCodigoFuncionario(),
                        admin.getPasswordHash(),
                        Papel.ADMINISTRADOR.name()
                );
            }

            // Procura pelo email
            var utilizador = users.findByEmailIgnoreCase(nome);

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

    /**
     * Cria uma exceção para credenciais inválidas.
     * @return mensagem de erro de autenticação
     */
    private static UsernameNotFoundException invalido() {

        return new UsernameNotFoundException(
                "Credenciais inválidas."
        );
    }

    /**
     * Cria a conta utilizada pelo Spring Security.
     * @param codigo identificador da conta
     * @param hash palavra-passe protegida
     * @param papel perfil da conta
     * @return dados da conta autenticada
     */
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

    /**
     * Verifica se o pedido vem de um cliente local.
     * @param pedido pedido HTTP recebido
     * @return true se cumprir as condições locais
     */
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
                pedido.getHeader("X-Cliente-Local"));
    }

    /**
     * Configura as permissões de acesso à API.
     * @param http configuração de segurança
     * @return cadeia de filtros de segurança
     * @throws Exception caso a configuração falhe
     */
    @Bean
    SecurityFilterChain regras(HttpSecurity http)
            throws Exception {

        String[] catalogo = {

                "/api/categorias/**",
                "/api/subcategorias/**",
                "/api/marcas/**"
        };

        return http

                .csrf(csrf -> csrf
                        .ignoringRequestMatchers(
                                PerdidosapiApplication::clienteLocal))

                .authorizeHttpRequests(a -> a

                        .dispatcherTypeMatchers(
                                DispatcherType.ERROR)
                        .permitAll()

                        // Swagger
                        .requestMatchers(GET,
                                "/api/csrf",
                                "/swagger-ui/**",
                                "/swagger-ui.html",
                                "/v3/api-docs/**")
                        .permitAll()

                        // Criar utilizadores
                        .requestMatchers(POST,
                                "/api/utilizadores")
                        .permitAll()

                        // A criação é validada pelo service
                        .requestMatchers(POST,
                                "/api/administradores")
                        .permitAll()

                        // Consultar a sessão
                        .requestMatchers(GET,
                                "/api/sessao")
                        .authenticated()

                        // Consultar categorias, subcategorias e marcas
                        .requestMatchers(GET, catalogo)
                        .authenticated()

                        // Alterar categorias, subcategorias e marcas
                        .requestMatchers(catalogo)
                        .hasRole(Papel.ADMINISTRADOR.name())

                        // Funcionalidades exclusivas do administrador
                        .requestMatchers(
                                "/api/administradores/**",
                                "/api/utilizadores/**",
                                "/api/registos/historico")
                        .hasRole(Papel.ADMINISTRADOR.name())

                        // Eliminar registos
                        .requestMatchers(DELETE,
                                "/api/registos/**")
                        .hasRole(Papel.ADMINISTRADOR.name())

                        // Alterar registos
                        .requestMatchers(PUT,
                                "/api/registos/*")
                        .hasRole(Papel.UTILIZADOR.name())

                        // Consultar registos
                        .requestMatchers(GET,
                                "/api/registos",
                                "/api/registos/*")
                        .authenticated()

                        // Criar registos
                        .requestMatchers(POST,
                                "/api/registos")
                        .authenticated()

                        .anyRequest().denyAll()
                )

                .requestCache(c -> c.disable())

                .exceptionHandling(e -> e
                        .authenticationEntryPoint(
                                (req, res, ex) ->
                                        res.setStatus(401)))

                // Login
                .formLogin(f -> f

                        .loginProcessingUrl("/api/login")

                        .successHandler(
                                (req, res, auth) ->
                                        res.setStatus(204))

                        .failureHandler(
                                (req, res, ex) ->
                                        res.setStatus(401))

                        .permitAll()
                )

                // Logout
                .logout(l -> l

                        .logoutUrl("/api/logout")

                        .invalidateHttpSession(true)

                        .deleteCookies("JSESSIONID")

                        .logoutSuccessHandler(
                                (req, res, auth) ->
                                        res.setStatus(204))
                )

                .build();
    }
}