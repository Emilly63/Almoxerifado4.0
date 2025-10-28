package com.example.demo.servico;

import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

import com.example.demo.entidade.movimentacao;
import com.example.demo.entidade.movimentacao.TipoMovimentacao;

@Service
public class MovimentacaoService {

    // ... (Seus outros campos/métodos, ex: MovimentacaoRepository)

    // Método que você já tinha (presumidamente OK)
    public List<movimentacao> buscarPorTipo(TipoMovimentacao tipo) {
        // ... sua lógica
        return List.of(); // Exemplo
    }

    // **********************************************
    // 1. NOVO/CORRIGIDO MÉTODO: Aceita um LocalDateTime, resolvendo o primeiro erro.
    // **********************************************
    public List<movimentacao> buscarPorData(LocalDateTime data) {
        // Aqui você usaria o repositório para buscar movimentações após/antes desta data.
        // Exemplo: movimentacaoRepository.findByDataAfter(data);
        return List.of(); // Exemplo
    }

    // **********************************************
    // 2. MÉTODO QUE O COMPILADOR NÃO ENCONTROU, resolvendo o segundo erro.
    // **********************************************
    public List<movimentacao> buscarPorInstrutor(Long idInstrutor) {
        // Aqui você usaria o repositório para buscar por id do instrutor.
        // Exemplo: movimentacaoRepository.findByInstrutorId(idInstrutor);
        return List.of(); // Exemplo
    }

    // Método que você já tinha (presumidamente OK)
    public void deletar(Integer id) {
        // ... sua lógica de delete
    }
}