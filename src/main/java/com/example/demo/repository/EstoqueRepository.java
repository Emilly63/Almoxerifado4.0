package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entidade.estoque;
import com.example.demo.entidade.Insumos;

import java.util.Optional;
import java.util.List;

@Repository
public interface EstoqueRepository extends JpaRepository<estoque, Long> {
    
    // Buscar estoque de um insumo específico
    Optional<estoque> findByInsumo(Insumos insumo);
    
    // Buscar todos os itens abaixo do mínimo
    List<estoque> findByQuantidade_disponivelLessThanEqual(Integer quantidadeMinima);
}
