package org.example.dronelog.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;


public class Piloto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPiloto;

    private String nome;

    private String email;

    private String registroAnac;

    private Boolean ativo;

    @OneToMany(mappedBy = "piloto")
    private List<MissaoVoo> missoes = new ArrayList<>();

    public Piloto() {
    }

    public Long getIdPiloto() {
        return idPiloto;
    }

    public void setIdPiloto(Long idPiloto) {
        this.idPiloto = idPiloto;
    }

    public String getNome () {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRegistroAnac() {return registroAnac; }

    public void setRegistroAnac(String registroAnac) {
        this.registroAnac = registroAnac;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }

    public List<MissaoVoo> getMissoes() {
        return missoes;
    }

    public void setMissoes(List<MissaoVoo> missoes) {
        this.missoes = missoes;
    }
}
