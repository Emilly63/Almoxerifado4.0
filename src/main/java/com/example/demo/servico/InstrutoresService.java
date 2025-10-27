package com.example.demo.servico;

import org.springframework.stereotype.Service;

import com.example.demo.entidade.Instrutores;
import com.example.demo.repository.InstrutoresRepository;

import java.util.List;
import java.util.Optional;

@Service
public class InstrutoresService {

    private final InstrutoresRepository instrutoresRepository;

    public InstrutoresService(InstrutoresRepository instrutoresRepository) {
        this.instrutoresRepository = instrutoresRepository;
    }

    // Listar todos os instrutores
    public List<Instrutores> listarTodos() {
        return instrutoresRepository.findAll();
    }

    // Buscar por ID
    public Optional<Instrutores> buscarPorId(Long id) {
        return instrutoresRepository.findById(id);
    }

    // Buscar por RA
    public Optional<Instrutores> buscarPorRa(Integer ra) {
        return instrutoresRepository.findByRa(ra);
    }

    // Buscar por e-mail (ex: login)
    public Optional<Instrutores> buscarPorEmail(String email) {
        return instrutoresRepository.findByEmail(email);
    }

    // Criar novo instrutor
    public Instrutores salvar(Instrutores instrutor) {
        return instrutoresRepository.save(instrutor);
    }

    // Atualizar dados
    public Instrutores atualizar(Long id, Instrutores atualizado) {
        return instrutoresRepository.findById(id)
                .map(instrutor -> {
                    instrutor.setNome(atualizado.getNome());
                    instrutor.setRa(atualizado.getRa());
                    instrutor.setTelefone(atualizado.getTelefone());
                    instrutor.setEmail(atualizado.getEmail());
                    instrutor.setPassword(atualizado.getPassword());
                    return instrutoresRepository.save(instrutor);
                })
                .orElseThrow(() -> new RuntimeException("Instrutor não encontrado"));
    }

    // Deletar instrutor
    public void deletar(Long id) {
        instrutoresRepository.deleteById(id);
    }

    // Autenticar (login simples)
    public boolean autenticar(String email, String senha) {
        return instrutoresRepository.findByEmail(email)
                .map(instrutor -> instrutor.getPassword().equals(senha))
                .orElse(false);
    }
}
