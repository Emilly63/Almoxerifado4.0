package com.example.demo.entidade;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
@Entity
public class Insumos {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Insumo;

    @Column(nullable = false, unique = true)
    private String nome;

    @Column(nullable = false)
    private Integer quantidadeTotal = 0;

    @Column(nullable = false)
    private String marca;

     
    @ManyToOne
    @JoinColumn(name = "id_categoria", nullable = false)
    private categoria categoria;

    

    public Insumos() {
        this.categoria = categoria;
    }

    public Insumos(categoria categoria, Long id_Insumo, String marca, String nome) {
        this.categoria = categoria;
        this.id_Insumo = id_Insumo;
        this.marca = marca;
        this.nome = nome;
    }

    // Getters e Setters
    public Long getId_Insumo() {
        return id_Insumo;
    }

    public void setId_Insumo(Long id_Insumo) {
        this.id_Insumo = id_Insumo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getQuantidadeTotal() {
        return quantidadeTotal;
    }

    public void setQuantidadeTotal(Integer quantidadeTotal) {
        this.quantidadeTotal = quantidadeTotal;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(categoria categoria) {
        this.categoria = categoria;
    }


}