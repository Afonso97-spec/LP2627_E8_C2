package com.upt.lp.perdidosapi.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "administrador")
public class Administrador {

    @Id
    @Column(name = "codigo_funcionario")
    private Long codigoFuncionario;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String email;

    protected Administrador() {
    }

    public Administrador(Long codigoFuncionario, String nome, String email) {
        this.codigoFuncionario = codigoFuncionario;
        this.nome = nome;
        this.email = email;
    }

    public Long getCodigoFuncionario() {
        return codigoFuncionario;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }
}