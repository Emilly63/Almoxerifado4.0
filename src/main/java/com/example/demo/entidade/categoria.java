package com.example.demo.entidade;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Classe que vira tabela no banco
public class categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    private Long id_categoria; // PK
    
     @Column(nullable = false)
    private String nome;

    public categoria(Long id_categoria, String nome) {
        this.id_categoria = id_categoria;
        this.nome = nome;
    }



     public Long getId_categoria() {
         return id_categoria;
     }

     public void setId_categoria(Long id_categoria) {
         this.id_categoria = id_categoria;
     }

     public String getNome() {
         return nome;
     }

     public void setNome(String nome) {
         this.nome = nome;
     } 
     
     
    
}

    
