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
public class reserva {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    private Long id_Reserva; // PK
    
     @Column(nullable = false)
    private Integer quantidade;

     @Column(nullable = false)
    private LocalDateTime data_reserva;

     @Column(nullable = false)
    private String codigo_reserva;
    
    //Relacionamentos
    @ManyToOne
    @JoinColumn(name = "id_instrutor", nullable = false)
    private Instrutores instrutores;

    @ManyToOne
    @JoinColumn(name = "id_Insumo", nullable = false)
    private Insumos insumo;

     public reserva(Long id_Reserva, Integer quantidade, LocalDateTime data_reserva, String codigo_reserva,
        Instrutores instrutores, Insumos insumo) {
      this.id_Reserva = id_Reserva;
      this.quantidade = quantidade;
      this.data_reserva = data_reserva;
      this.codigo_reserva = codigo_reserva;
      this.instrutores = instrutores;
      this.insumo = insumo;
     }

    public Long getId_Reserva() {
        return id_Reserva;
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public LocalDateTime getData_reserva() {
        return data_reserva;
    }

    public String getCodigo_reserva() {
        return codigo_reserva;
    }

    public Instrutores getInstrutores() {
        return instrutores;
    }

    public Insumos getInsumo() {
        return insumo;
    }

    public void setId_Reserva(Long id_Reserva) {
        this.id_Reserva = id_Reserva;
    }

    public void setQuantidade(Integer quantidade) {
        this.quantidade = quantidade;
    }

    public void setData_reserva(LocalDateTime data_reserva) {
        this.data_reserva = data_reserva;
    }

    public void setCodigo_reserva(String codigo_reserva) {
        this.codigo_reserva = codigo_reserva;
    }

    public void setInstrutores(Instrutores instrutores) {
        this.instrutores = instrutores;
    }

    public void setInsumo(Insumos insumo) {
        this.insumo = insumo;
    }

   

}