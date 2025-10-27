package com.example.demo.controle;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.example.demo.entidade.categoria;
import com.example.demo.servico.CategoriaService;

@RestController
@RequestMapping("/api/categorias")
@CrossOrigin(origins = "*") // permite chamadas externas (ex: frontend Angular ou tablet)
public class CategoriaController {

    private final CategoriaService categoriaService;

    public CategoriaController(CategoriaService categoriaService) {
        this.categoriaService = categoriaService;
    }

    @GetMapping
    public ResponseEntity<List<categoria>> listarCategorias() {
        return ResponseEntity.ok(categoriaService.listarCategorias());
    }

    @GetMapping("/{id}")
    public ResponseEntity<categoria> buscarPorId(@PathVariable Long id) {
        return categoriaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<categoria> criarCategoria(@RequestBody categoria novaCategoria) {
        return ResponseEntity.ok(categoriaService.salvarCategoria(novaCategoria));
    }

    @PutMapping("/{id}")
    public ResponseEntity<categoria> atualizarCategoria(@PathVariable Long id, @RequestBody categoria categoriaAtualizada) {
        return ResponseEntity.ok(categoriaService.atualizarCategoria(id, categoriaAtualizada));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarCategoria(@PathVariable Long id) {
        categoriaService.deletarCategoria(id);
        return ResponseEntity.noContent().build();
    }
}
