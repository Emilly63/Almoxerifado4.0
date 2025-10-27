package com.example.demo.entidade; 

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity 
public class Localizacao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) 
    private Long id_localizacao; 

    @Column(nullable = false, unique = true)
    private String nome;

    public Localizacao(Long id_localizacao, String nome) {
        this.id_localizacao = id_localizacao;
        this.nome = nome;
    }

    public Long getId_localizacao() {
        return id_localizacao;
    }

    public String getNome() {
        return nome;
    }

    public void setId_localizacao(Long id_localizacao) {
        this.id_localizacao = id_localizacao;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }


}
