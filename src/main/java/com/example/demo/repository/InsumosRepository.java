package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entidade.Insumos;
import com.example.demo.entidade.categoria;
import java.util.List;
import java.util.Optional;

@Repository
public interface InsumosRepository extends JpaRepository<Insumos, Long> {

    // Buscar por nome
    Optional<Insumos> findByNome(String nome);

    // Buscar por categoria
    List<Insumos> findByCategoria(categoria categoria);
}
