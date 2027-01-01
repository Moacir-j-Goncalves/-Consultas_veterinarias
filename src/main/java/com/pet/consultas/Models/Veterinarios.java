
package com.pet.consultas.Models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "veterinario")
public class Veterinarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "nome", columnDefinition = "VARCHAR(100)", nullable = false)
    private String nome;

    @Column(name = "crmv", columnDefinition = "VARCHAR(20)", nullable = false, unique = true)
    private String crmv;

    @Column(name = "especialidade", columnDefinition = "VARCHAR(60)")
    private String especialidade;

    @Column(name = "telefone", columnDefinition = "VARCHAR(20)")
    private String telefone;

    public Veterinarios() {
    }

    public Veterinarios(String nome, String crmv, String especialidade, String telefone) {
        this.nome = nome;
        this.crmv = crmv;
        this.especialidade = especialidade;
        this.telefone = telefone;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv) {
        this.crmv = crmv;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
