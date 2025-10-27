package com.example.demo.servico;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entidade.Manutencao;
import com.example.demo.repository.ManutencaoRepository;

@Service
public class ManutencaoService {

    private final ManutencaoRepository manutencaoRepositorio;

    @Autowired
    public ManutencaoService(ManutencaoRepository manutencaoRepositorio) {
        this.manutencaoRepositorio = manutencaoRepositorio;
    }

    public List<Manutencao> listarTodas() {
        return manutencaoRepositorio.findAll();
    }

    public Optional<Manutencao> buscarPorId(Long id) {
        return manutencaoRepositorio.findById(id);
    }

    public Manutencao salvar(Manutencao manutencao) {
        return manutencaoRepositorio.save(manutencao);
    }

    public Manutencao atualizar(Long id, Manutencao dadosAtualizados) {
        return manutencaoRepositorio.findById(id)
                .map(manutencao -> {
                    manutencao.setDescricao(dadosAtualizados.getDescricao());
                    manutencao.setData_inicio(dadosAtualizados.getData_inicio());
                    manutencao.setData_fim(dadosAtualizados.getData_fim());
                    manutencao.setStatus(dadosAtualizados.getStatus());
                    manutencao.setInsumo(dadosAtualizados.getInsumo());
                    return manutencaoRepositorio.save(manutencao);
                })
                .orElseThrow(() -> new RuntimeException("Manutenção não encontrada"));
    }

    public void deletar(Long id) {
        manutencaoRepositorio.deleteById(id);
    }

    public List<Manutencao> buscarPorStatus(Manutencao.Status status) {
        return manutencaoRepositorio.findByStatus(status);
    }

    public List<Manutencao> buscarPorInsumo(Long idInsumo) {
        return manutencaoRepositorio.findByInsumo_Id(idInsumo);
    }
}
