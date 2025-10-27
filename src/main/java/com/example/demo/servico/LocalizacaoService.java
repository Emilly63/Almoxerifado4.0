package com.example.demo.servico;

import org.springframework.stereotype.Service;

import com.example.demo.entidade.Localizacao;
import com.example.demo.repository.LocalizacaoRepository;

import java.util.List;
import java.util.Optional;

@Service
public class LocalizacaoService {

    private final LocalizacaoRepository localizacaoRepository;

    public LocalizacaoService(LocalizacaoRepository localizacaoRepository) {
        this.localizacaoRepository = localizacaoRepository;
    }

    // Listar todas as localizações
    public List<Localizacao> listarTodas() {
        return localizacaoRepository.findAll();
    }

    // Buscar por ID
    public Optional<Localizacao> buscarPorId(Long id) {
        return localizacaoRepository.findById(id);
    }

    // Buscar por nome
    public Optional<Localizacao> buscarPorNome(String nome) {
        return localizacaoRepository.findByNome(nome);
    }

    // Criar nova localização
    public Localizacao salvar(Localizacao localizacao) {
        return localizacaoRepository.save(localizacao);
    }

    // Atualizar localização existente
    public Localizacao atualizar(Long id, Localizacao atualizada) {
        return localizacaoRepository.findById(id)
                .map(l -> {
                    l.setNome(atualizada.getNome());
                    return localizacaoRepository.save(l);
                })
                .orElseThrow(() -> new RuntimeException("Localização não encontrada"));
    }

    // Deletar localização
    public void deletar(Long id) {
        localizacaoRepository.deleteById(id);
    }
}
