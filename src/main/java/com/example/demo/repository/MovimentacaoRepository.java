package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entidade.movimentacao;
import java.util.List;

@Repository
public interface MovimentacaoRepository extends JpaRepository<movimentacao, Integer> {

    List<movimentacao> findByInstrutores_Id_instrutores(Long idInstrutor);

    List<movimentacao> findByInsumo_Id_Insumo(Long idInsumo);

    List<movimentacao> findByTipo(movimentacao.TipoMovimentacao tipo);
}
