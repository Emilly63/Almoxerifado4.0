package com.example.demo.servico;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entidade.Manutencao;
import com.example.demo.repository.ManutencaoRepository;

@Service
public class ManutencaoService {

    private final ManutencaoRepository manutencaoRepository;

    @Autowired
    public ManutencaoService(ManutencaoRepository manutencaoRepository) {
        this.manutencaoRepository = manutencaoRepository;
    }

    // Listar todas as manutenções
    public List<Manutencao> listarTodas() {
        return manutencaoRepository.findAll();
    }

    // Buscar por ID
    public Optional<Manutencao> buscarPorId(Long id) {
        return manutencaoRepository.findById(id);
    }

    // Buscar por insumo
    public List<Manutencao> buscarPorInsumo(Long idInsumo) {
        return manutencaoRepository.findByInsumo_Id(idInsumo);
    }

    // Buscar por status
    public List<Manutencao> buscarPorStatus(Manutencao.Status status) {
        return manutencaoRepository.findByStatus(status);
    }

    // Criar ou salvar manutenção
    public Manutencao salvar(Manutencao manutencao) {
        return manutencaoRepository.save(manutencao);
    }

    // Atualizar manutenção
    public Manutencao atualizar(Long id, Manutencao dadosAtualizados) {
        return manutencaoRepository.findById(id)
                .map(manutencao -> {
                    manutencao.setDescricao(dadosAtualizados.getDescricao());
                    manutencao.setData_inicio(dadosAtualizados.getData_inicio());
                    manutencao.setData_fim(dadosAtualizados.getData_fim());
                    manutencao.setStatus(dadosAtualizados.getStatus());
                    manutencao.setInsumo(dadosAtualizados.getInsumo());
                    return manutencaoRepository.save(manutencao);
                })
                .orElseThrow(() -> new RuntimeException("Manutenção não encontrada com id " + id));
    }

    // Deletar manutenção
    public void deletar(Long id) {
        manutencaoRepository.deleteById(id);
    }
}
