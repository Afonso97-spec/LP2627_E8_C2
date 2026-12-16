package com.upt.lp.perdidosapi.repository;

import java.util.List;
import java.util.Optional;

import jakarta.persistence.LockModeType;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.upt.lp.perdidosapi.entity.Registo;

public interface RegistoRepository
        extends JpaRepository<Registo, Long> {

    /**
     * Procura um registo pertencente ao utilizador
     * autenticado e protege a operação de alteração.
     */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("""
            select r from Registo r
            where r.id = :id
            and r.utilizador.codigo = :codigo
            """)
    Optional<Registo> procurarParaAlterar(
            @Param("id") long id,
            @Param("codigo") long codigo
    );

    /**
     * Lista os registos de um utilizador.
     */
    List<Registo> findByUtilizador_Codigo(long codigo);

    /**
     * Lista os registos por ordem decrescente
     * de data e hora.
     */
    List<Registo> findAllByOrderByDataDescHoraDesc();

}