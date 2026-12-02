package com.upt.lp.perdidosapi.controller;

import java.net.URI;

import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.upt.lp.perdidosapi.entityDTOs.AdministradorDTO;
import com.upt.lp.perdidosapi.service.AdministradorService;

@RestController
@Profile("dev")
@RequestMapping("/api/administradores")
public class AdministradorController {

    private final AdministradorService service;

    public AdministradorController(AdministradorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<AdministradorDTO> criar(
            @RequestBody AdministradorDTO dto) {

        AdministradorDTO criado = service.criarAdministrador(dto);

        URI localizacao = ServletUriComponentsBuilder.fromCurrentRequestUri()
                .path("/{codigoFuncionario}")
                .buildAndExpand(criado.codigoFuncionario())
                .toUri();

        return ResponseEntity.created(localizacao).body(criado);
    }

    @GetMapping("/{codigoFuncionario}")
    public AdministradorDTO obter(
            @PathVariable("codigoFuncionario") long codigoFuncionario) {

        return service.obterAdministrador(codigoFuncionario);
    }
}