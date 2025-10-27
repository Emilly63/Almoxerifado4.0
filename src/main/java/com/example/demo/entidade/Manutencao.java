package com.example.demo.entidade;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Manutencao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_Manutencao;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private LocalDate data_inicio;

    @Column(nullable = false)
    private LocalDate data_fim;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @ManyToOne
    @JoinColumn(name = "id_insumo", nullable = false)
    private Insumos insumo;

    public Manutencao() {
        // Construtor vazio exigido pelo JPA
    }

    public Manutencao(String descricao, LocalDate data_inicio, LocalDate data_fim, Status status, Insumos insumo) {
        this.descricao = descricao;
        this.data_inicio = data_inicio;
        this.data_fim = data_fim;
        this.status = status;
        this.insumo = insumo;
    }

    // Getters e Setters
    public Long getId_Manutencao() {
        return id_Manutencao;
    }

    public void setId_Manutencao(Long id_Manutencao) {
        this.id_Manutencao = id_Manutencao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getData_inicio() {
        return data_inicio;
    }

    public void setData_inicio(LocalDate data_inicio) {
        this.data_inicio = data_inicio;
    }

    public LocalDate getData_fim() {
        return data_fim;
    }

    public void setData_fim(LocalDate data_fim) {
        this.data_fim = data_fim;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public Insumos getInsumo() {
        return insumo;
    }

    public void setInsumo(Insumos insumo) {
        this.insumo = insumo;
    }

    // Enum interno
    public enum Status {
        EM_ANDAMENTO,
        CONCLUIDA,
        CANCELADA
    }
}
