package com.upt.lp.perdidosapi.service;

import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import com.upt.lp.perdidosapi.entity.Administrador;
import com.upt.lp.perdidosapi.entityDTOs.AdministradorDTO;
import com.upt.lp.perdidosapi.entityDTOs.CriarAdministradorDTO;
import com.upt.lp.perdidosapi.repository.AdministradorRepository;

import jakarta.persistence.EntityManager;
import jakarta.servlet.http.HttpServletRequest;

@Service
public class AdministradorService {

    private final AdministradorRepository repository;

    private final EntityManager entityManager;
    private final PasswordEncoder passwordEncoder;

    private final AutenticacaoService autenticacao;

    private final TransactionTemplate transacao;

    /**
     * Construtor do serviço de administradores.
     * @param repository repositório de administradores
     * @param entityManager gestor de entidades
     * @param passwordEncoder codificador de palavras-passe
     * @param autenticacao serviço de autenticação
     * @param gestor gestor de transações
     */
    public AdministradorService(
            AdministradorRepository repository,
            EntityManager entityManager,
            PasswordEncoder passwordEncoder,
            AutenticacaoService autenticacao,
            PlatformTransactionManager gestor) {

        this.repository = repository;
        this.entityManager = entityManager;
        this.passwordEncoder = passwordEncoder;
        this.autenticacao = autenticacao;
        this.transacao = new TransactionTemplate(gestor);
    }

    /**
     * Verifica se existe um administrador com palavra-passe.
     * @return true caso exista um administrador ativo
     */
    private boolean existeAdministradorAtivo() {

        return !entityManager.createQuery(
                "select a.codigoFuncionario from Administrador a "
                + "where a.passwordHash is not null",
                Long.class)
                .setMaxResults(1)
                .getResultList()
                .isEmpty();
    }

    /**
     * Verifica se o pedido foi realizado localmente.
     * @param pedido pedido HTTP
     * @return true caso seja um pedido local permitido
     */
    public static boolean pedidoLocal(HttpServletRequest pedido) {

        var locais = Set.of(
                "127.0.0.1",
                "::1",
                "0:0:0:0:0:0:0:1"
        );

        return locais.contains(pedido.getRemoteAddr())
                && locais.contains(pedido.getLocalAddr())
                && Set.of("localhost", "127.0.0.1", "[::1]")
                        .contains(pedido.getServerName())
                && pedido.getHeader("Forwarded") == null
                && pedido.getHeader("X-Forwarded-For") == null
                && pedido.getHeader("Origin") == null
                && pedido.getHeader("Referer") == null
                && pedido.getHeader("Sec-Fetch-Mode") == null
                && pedido.getHeader("Sec-Fetch-Site") == null;
    }

    /**
     * Cria um administrador após verificar as permissões.
     * @param dto dados do administrador
     * @param pedido pedido HTTP
     * @return administrador criado
     */
    public synchronized AdministradorDTO criarAdministrador(
            CriarAdministradorDTO dto,
            HttpServletRequest pedido) {

        var auth = SecurityContextHolder
                .getContext()
                .getAuthentication();

        boolean inicial = auth == null
                || auth instanceof AnonymousAuthenticationToken;

        if (inicial) {

            if (!pedidoLocal(pedido)) {

                throw new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "Configuração apenas local."
                );
            }

        } else if (!auth.isAuthenticated()
                || !AutenticacaoService.atual().administrador()) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Acesso reservado ao administrador."
            );
        }

        return transacao.execute(status -> {

            if (inicial && existeAdministradorAtivo()) {

                throw new ResponseStatusException(
                        HttpStatus.FORBIDDEN,
                        "Inicia sessão como administrador."
                );
            }

            return guardar(dto, inicial);
        });
    }

    /**
     * Valida e guarda os dados do administrador.
     * @param dto dados do administrador
     * @param inicial indica se é a configuração inicial
     * @return administrador guardado
     */
    private AdministradorDTO guardar(
            CriarAdministradorDTO dto,
            boolean inicial) {

        if (dto.codigoFuncionario() == null
                || dto.codigoFuncionario() <= 0
                || dto.codigoFuncionario().toString().length() > 18) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Indica um código de funcionário positivo."
            );
        }

        if (dto.nome() == null || dto.nome().isBlank()) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "O nome do administrador é obrigatório."
            );
        }

        if (dto.email() == null
                || !dto.email().trim()
                        .matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Indica um email válido."
            );
        }

        if (dto.password() == null || dto.password().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "A palavra-passe do administrador é obrigatória.");
        }

        // Permite configurar uma conta antiga sem palavra-passe
        if (inicial && repository.count() != 0) {

            Administrador anterior = repository
                    .findById(dto.codigoFuncionario())
                    .orElseThrow(() ->
                            new ResponseStatusException(
                                    HttpStatus.CONFLICT,
                                    "Usa o código de um administrador existente."
                            ));

            if (anterior.getPasswordHash() != null
                    || !anterior.getEmail()
                            .equalsIgnoreCase(dto.email().trim())
                    || !anterior.getNome().equals(dto.nome().trim())) {

                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Os dados não coincidem."
                );
            }

            anterior.setPasswordHash(
                    autenticacao.proteger(dto.password())
            );

            return toDTO(anterior);
        }

        if (repository.existsById(dto.codigoFuncionario())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Código de funcionário já registado.");
        }

        // Verificar emails repetidos
        if (autenticacao.emailOcupado(dto.email().trim())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Email já registado."
            );
        }

        // Verificar códigos repetidos
        if (repository.existsById(dto.codigoFuncionario())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Já existe um administrador com esse código."
            );
        }

        String passwordHash = passwordEncoder.encode(dto.password());

        Administrador administrador = new Administrador(

                dto.codigoFuncionario(),
                dto.nome().trim(),
                dto.email().trim(),
                passwordHash);

        // Proteger a palavra-passe
        administrador.setPasswordHash(
                autenticacao.proteger(dto.password())
        );

        entityManager.persist(administrador);

        return toDTO(administrador);
    }

    /**
     * Consulta um administrador pelo código de funcionário.
     * @param codigoFuncionario código do administrador
     * @return administrador encontrado
     */
    @Transactional(readOnly = true)
    public AdministradorDTO obterAdministrador(long codigoFuncionario) {
        Administrador administrador = repository
                .findById(codigoFuncionario)

                .orElse(null);

        if (administrador == null) {

            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Administrador inexistente: "
                    + codigoFuncionario
            );
        }

        return toDTO(administrador);
    }

    /**
     * Converte a entidade Administrador num DTO.
     * @param administrador entidade a converter
     * @return administrador em formato DTO
     */
    private AdministradorDTO toDTO(
            Administrador administrador) {

        return new AdministradorDTO(

                administrador.getCodigoFuncionario(),
                administrador.getNome(),
                administrador.getEmail());
    }
}