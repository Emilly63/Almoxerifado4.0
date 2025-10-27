package com.example.demo.servico;

import org.springframework.stereotype.Service;

import com.example.demo.entidade.Insumos;
import com.example.demo.entidade.categoria;
import com.example.demo.repository.InsumosRepository;

import java.util.List;
import java.util.Optional;

@Service
public class InsumosService {

    private final InsumosRepository insumosRepository;

    public InsumosService(InsumosRepository insumosRepository) {
        this.insumosRepository = insumosRepository;
    }

    // Listar todos os insumos
    public List<Insumos> listarTodos() {
        return insumosRepository.findAll();
    }

    // Buscar por ID
    public Optional<Insumos> buscarPorId(Long id) {
        return insumosRepository.findById(id);
    }

    // Buscar por nome
    public Optional<Insumos> buscarPorNome(String nome) {
        return insumosRepository.findByNome(nome);
    }

    // Buscar por categoria
    public List<Insumos> buscarPorCategoria(categoria categoria) {
        return insumosRepository.findByCategoria(categoria);
    }

    // Criar ou salvar novo insumo
    public Insumos salvar(Insumos insumo) {
        if (insumo.getQuantidadeTotal() == null) {
            insumo.setQuantidadeTotal(0);
        }
        return insumosRepository.save(insumo);
    }

    // Atualizar insumo
    public Insumos atualizar(Long id, Insumos atualizado) {
        return insumosRepository.findById(id)
                .map(insumo -> {
                    insumo.setNome(atualizado.getNome());
                    insumo.setMarca(atualizado.getMarca());
                    insumo.setQuantidadeTotal(atualizado.getQuantidadeTotal());
                    insumo.setCategoria(atualizado.getCategoria());
                    return insumosRepository.save(insumo);
                })
                .orElseThrow(() -> new RuntimeException("Insumo não encontrado"));
    }

    // Deletar insumo
    public void deletar(Long id) {
        insumosRepository.deleteById(id);
    }

    // Atualizar quantidade total (para movimentação de estoque)
    public Insumos atualizarQuantidade(Long id, int novaQuantidade) {
        Insumos insumo = insumosRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Insumo não encontrado"));
        insumo.setQuantidadeTotal(novaQuantidade);
        return insumosRepository.save(insumo);
    }
}
