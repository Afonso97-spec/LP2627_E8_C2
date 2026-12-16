package com.upt.lp.perdidosapi.entity;
import com.fasterxml.jackson.annotation.JsonIgnore;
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
    
    @Column(name = "password_hash")
    private String passwordHash;

    // Nullable enquanto existirem administradores antigos sem hash.
    @Column(name = "password_hash")
    private String passwordHash;

    protected Administrador() {
    }

    public Administrador(
            Long codigoFuncionario,
            String nome,
            String email,
            String passwordHash) {
        this.codigoFuncionario = codigoFuncionario;
        this.nome = nome;
        this.email = email;
        this.passwordHash = passwordHash;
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

    @JsonIgnore
    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

}