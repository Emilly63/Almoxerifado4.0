package com.example.demo.servico;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entidade.categoria;
import com.example.demo.repository.CategoriaRepository;

@Service
public class CategoriaService {

   @Autowired
    private CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<categoria> listarCategorias() {
        return categoriaRepository.findAll();
    }

    public Optional<categoria> buscarPorId(Long id) {
        return categoriaRepository.findById(id);
    }

    public categoria salvarCategoria(categoria cat) {
        return categoriaRepository.save(cat);
    }

    public categoria atualizarCategoria(Long id, categoria catAtualizada) {
        return categoriaRepository.findById(id)
            .map(c -> {
                c.setNome(catAtualizada.getNome());
                return categoriaRepository.save(c);
            }).orElseThrow(() -> new RuntimeException("nconCategoria não etrada"));
    }

    public void deletarCategoria(Long id) {
        categoriaRepository.deleteById(id);
    }
}
