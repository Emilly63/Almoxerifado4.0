package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.entidade.Manutencao;

@Repository
public interface ManutencaoRepository extends JpaRepository<Manutencao, Long> {

    // Buscar manutenções por insumo
    List<Manutencao> findByInsumo_Id(Long idInsumo);

    // Buscar manutenções por status
    List<Manutencao> findByStatus(Manutencao.Status status);
}
