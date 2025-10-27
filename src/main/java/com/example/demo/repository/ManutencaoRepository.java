package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entidade.Manutencao;
import com.example.demo.entidade.Manutencao.Status;

@Repository
public interface ManutencaoRepository extends JpaRepository<Manutencao, Long> {

    // Buscar manutenções por status
    List<Manutencao> findByStatus(Status status);

    // Buscar manutenções relacionadas a um insumo específico
    List<Manutencao> findByInsumo_Id(Long idInsumo);
}
