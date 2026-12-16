package com.upt.lp.perdidosapi.controller;

import java.net.URI;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.upt.lp.perdidosapi.entityDTOs.HistoricoRegistosDTO;
import com.upt.lp.perdidosapi.entityDTOs.RegistoDTO;
import com.upt.lp.perdidosapi.service.RegistoService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/registos")
@Tag(
        name = "Registos",
        description = "Objetos perdidos e encontrados."
)
public class RegistoController {

    private final RegistoService service;

    public RegistoController(RegistoService service) {

        this.service = service;
    }

    @Operation(summary = "Listar registos")
    @GetMapping
    public List<RegistoDTO> listar() {

        return service.listar();
    }

    @Operation(summary = "Consultar registo por ID")
    @GetMapping("/{id}")
    public RegistoDTO obter(
            @PathVariable("id") long id) {

        return service.obterRegisto(id);
    }

    @Operation(summary = "Consultar histórico de registos")
    @GetMapping("/historico")
    public HistoricoRegistosDTO consultarHistorico() {

        return service.consultarHistorico();
    }

    @Operation(summary = "Criar registo")
    @PostMapping
    public ResponseEntity<RegistoDTO> criar(
            @RequestBody RegistoDTO dto) {

        RegistoDTO criado =
                service.criarRegisto(dto);

        URI localizacao =
                ServletUriComponentsBuilder
                        .fromCurrentRequestUri()
                        .path("/{id}")
                        .buildAndExpand(criado.id())
                        .toUri();

        return ResponseEntity
                .created(localizacao)
                .body(criado);
    }

    @Operation(summary = "Atualizar registo")
    @PutMapping("/{id}")
    public RegistoDTO atualizar(
            @PathVariable("id") long id,
            @RequestBody RegistoDTO dto) {

        return service.atualizarDTO(id, dto);
    }

    /**
     * Permite ao utilizador confirmar
     * que recuperou o seu objeto.
     */
    @Operation(
            summary = "Marcar objeto como recuperado"
    )
    @PutMapping("/{id}/recuperado")
    public RegistoDTO recuperar(
            @PathVariable("id") long id) {

        return service.recuperar(id);
    }

    @Operation(summary = "Eliminar registo")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(
            @PathVariable("id") long id) {

        service.eliminarRegisto(id);

        return ResponseEntity
                .noContent()
                .build();
    }
}