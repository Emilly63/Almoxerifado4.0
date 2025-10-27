package com.example.demo.entidade;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity // Classe que vira tabela no banco
public class estoque {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    private Long id_estoque; // PK

    @ManyToOne
    @JoinColumn(name = "id_insumo", nullable = false)
    private Insumos insumo; // FK

    @Column(nullable = false)
    private Integer quantidade_disponivel; 

    @Column(nullable = false)
    private Integer quantidade_minima; 

    @Column(nullable = false)
    private LocalDateTime ultima_atualizacao;

    public estoque(Long id_estoque, Insumos insumo, Integer quantidade_disponivel, Integer quantidade_minima, LocalDateTime ultima_atualizacao) {
        this.id_estoque = id_estoque;
        this.insumo = insumo;
        this.quantidade_disponivel = quantidade_disponivel;
        this.quantidade_minima = quantidade_minima;
        this.ultima_atualizacao = ultima_atualizacao;
    }
    
    // Getters e Setters
    public Long getId_estoque() {
        return id_estoque;
    }

    public void setId_estoque(Long id_estoque) {
        this.id_estoque = id_estoque;
    }

    public Insumos getInsumo() {
        return insumo;
    }

    public void setInsumo(Insumos insumo) {
        this.insumo = insumo;
    }

    // Conveniência: retorna o id do insumo quando disponível
    public Long getId_Insumo() {
        return insumo != null ? insumo.getId_Insumo() : null;
    }

    public Integer getQuantidade_disponivel() {
        return quantidade_disponivel;
    }

    public void setQuantidade_disponivel(Integer quantidade_disponivel) {
        this.quantidade_disponivel = quantidade_disponivel;
    }

    public Integer getQuantidade_minima() {
        return quantidade_minima;
    }

    public void setQuantidade_minima(Integer quantidade_minima) {
        this.quantidade_minima = quantidade_minima;
    }

    public LocalDateTime getUltima_atualizacao() {
        return ultima_atualizacao;
    }

    public void setUltima_atualizacao(LocalDateTime ultima_atualizacao) {
        this.ultima_atualizacao = ultima_atualizacao;
    }
}