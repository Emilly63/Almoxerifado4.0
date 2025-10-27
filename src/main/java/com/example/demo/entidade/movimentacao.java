package com.example.demo.entidade;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
public class movimentacao {

    public movimentacao(LocalDateTime data_hora, Integer id_Movimentacao, Instrutores instrutores, Insumos insumo, TipoMovimentacao tipo) {
        this.data_hora = data_hora;
        this.id_Movimentacao = id_Movimentacao;
        this.instrutores = instrutores;
        this.insumo = insumo;
        this.tipo = tipo;
    }

   
    public enum TipoMovimentacao {
        entrada, saida
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_Movimentacao;

    @Enumerated(EnumType.STRING)
    private TipoMovimentacao tipo;

    @Column(nullable = false)
    private LocalDateTime data_hora;

    //Relacionamentos
    @ManyToOne
    @JoinColumn(name = "id_instrutores", nullable = false)
    private Instrutores instrutores; //FK

    @ManyToOne
    @JoinColumn(name = "id_insumo", nullable = false)
    private Insumos insumo; //FK 

    



   //Getters e Setters
   public Integer getId_Movimentacao() {
        return id_Movimentacao;
    }

    public void setId_Movimentacao(Integer id_Movimentacao) {
        this.id_Movimentacao = id_Movimentacao;
    }

    public TipoMovimentacao getTipo() {
        return tipo;
    }

    public void setTipo(TipoMovimentacao tipo) {
        this.tipo = tipo;
    }

    public LocalDateTime getData_hora() {
        return data_hora;
    }

    public void setData_hora(LocalDateTime data_hora) {
        this.data_hora = data_hora;
    }

    public Instrutores getInstrutor() {
        return instrutores;
    }

    public void setInstrutor( Instrutores instrutor) {
        this.instrutores = instrutor;
    }

    public Insumos getInsumo() {
        return insumo;
    }

    public void setInsumo(Insumos insumo) {
        this.insumo = insumo;
    }
}
