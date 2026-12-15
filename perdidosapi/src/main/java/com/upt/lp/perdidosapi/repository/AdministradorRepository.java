package com.upt.lp.perdidosapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upt.lp.perdidosapi.entity.Administrador;

public interface AdministradorRepository
        extends JpaRepository<Administrador, Long> {

    List<Administrador> findTop2ByEmailIgnoreCase(
            String email);

    boolean existsByEmailIgnoreCase(String email);

}