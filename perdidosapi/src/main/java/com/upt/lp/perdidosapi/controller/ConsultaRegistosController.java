package com.upt.lp.perdidosapi.controller;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.upt.lp.perdidosapi.entity.Estado;
import com.upt.lp.perdidosapi.entityDTOs.SubCategoriaDTO;

import jakarta.persistence.EntityManager;

@RestController
@Transactional(readOnly = true)
public class ConsultaRegistosController {

    private final EntityManager em;

    public ConsultaRegistosController(EntityManager em) {
        this.em = em;
    }

    /**
     * Dados disponíveis para consulta
     * dos objetos encontrados.
     */
    public record Encontrado(
            Long id,
            String titulo,
            Long categoriaId,
            Long subcategoriaId,
            Long marcaId,
            String local,
            LocalDate data,
            LocalTime hora,
            Estado estado
    ) {}

    /**
     * Lista todos os objetos encontrados.
     * Não devolve os dados do utilizador
     * nem a descrição privada.
     */
    @GetMapping("/api/registos/encontrados")
    public List<Encontrado> encontrados() {

        return em.createQuery("""
                select r.id,
                       r.titulo,
                       r.categoria.id,
                       r.subcategoria.id,
                       m.id,
                       r.local,
                       r.data,
                       r.hora,
                       r.estado
                from Registo r
                left join r.marca m
                where r.estado = :estado
                order by r.data desc,
                         r.hora desc,
                         r.id desc
                """, Encontrado.class)

                .setParameter(
                        "estado",
                        Estado.ENCONTRADO
                )

                .getResultList();
    }

    /**
     * Lista todas as subcategorias
     * para utilização nos filtros.
     */
    @GetMapping("/api/subcategorias")
    public List<SubCategoriaDTO> subcategorias() {

        return em.createQuery("""
                select s.id,
                       s.nome,
                       s.pertence.id
                from SubCategoria s
                order by s.nome
                """, SubCategoriaDTO.class)

                .getResultList();
    }
}
