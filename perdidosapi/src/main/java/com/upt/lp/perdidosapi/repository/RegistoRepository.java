package com.upt.lp.perdidosapi.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.upt.lp.perdidosapi.entity.Registo;

public interface RegistoRepository
        extends JpaRepository<Registo, Long> {

    List<Registo> findByUtilizador_Codigo(long codigo);

    List<Registo> findAllByOrderByDataDescHoraDesc();

}
