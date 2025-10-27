package com.example.demo.servico;

import org.springframework.stereotype.Service;

import com.example.demo.entidade.estoque;
import com.example.demo.entidade.Insumos;
import com.example.demo.repository.EstoqueRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class EstoqueService {

    private final EstoqueRepository estoqueRepository;

    public EstoqueService(EstoqueRepository estoqueRepository) {
        this.estoqueRepository = estoqueRepository;
    }

    // Listar todos os estoques
    public List<estoque> listarTodos() {
        return estoqueRepository.findAll();
    }

    // Buscar estoque por ID
    public Optional<estoque> buscarPorId(Long id) {
        return estoqueRepository.findById(id);
    }

    // Salvar novo estoque
    public estoque salvar(estoque e) {
        e.setUltima_atualizacao(LocalDateTime.now());
        return estoqueRepository.save(e);
    }

    // Atualizar estoque existente
    public estoque atualizar(Long id, estoque novo) {
        return estoqueRepository.findById(id)
                .map(e -> {
                    e.setInsumo(novo.getInsumo());
                    e.setQuantidade_disponivel(novo.getQuantidade_disponivel());
                    e.setQuantidade_minima(novo.getQuantidade_minima());
                    e.setUltima_atualizacao(LocalDateTime.now());
                    return estoqueRepository.save(e);
                })
                .orElseThrow(() -> new RuntimeException("Estoque não encontrado"));
    }

    // Deletar
    public void deletar(Long id) {
        estoqueRepository.deleteById(id);
    }

    // Atualizar quantidade (ex: retirada ou devolução)
    public estoque atualizarQuantidade(Long id, int novaQuantidade) {
        estoque e = estoqueRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estoque não encontrado"));
        e.setQuantidade_disponivel(novaQuantidade);
        e.setUltima_atualizacao(LocalDateTime.now());
        return estoqueRepository.save(e);
    }

    // Listar itens abaixo do estoque mínimo
    public List<estoque> listarItensAbaixoDoMinimo() {
        return estoqueRepository.findByQuantidade_disponivelLessThanEqual(5); // exemplo
    }
}
