package com.example.demo.controle;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entidade.Insumos;
import com.example.demo.entidade.categoria;
import com.example.demo.servico.InsumosService;

import java.util.List;

@RestController
@RequestMapping("/api/insumos")
@CrossOrigin(origins = "*")
public class InsumosController {

    private final InsumosService insumosService;

    public InsumosController(InsumosService insumosService) {
        this.insumosService = insumosService;
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<Insumos>> listarTodos() {
        return ResponseEntity.ok(insumosService.listarTodos());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Insumos> buscarPorId(@PathVariable Long id) {
        return insumosService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por nome
    @GetMapping("/nome/{nome}")
    public ResponseEntity<Insumos> buscarPorNome(@PathVariable String nome) {
        return insumosService.buscarPorNome(nome)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar novo insumo
    @PostMapping
    public ResponseEntity<Insumos> criar(@RequestBody Insumos novo) {
        return ResponseEntity.ok(insumosService.salvar(novo));
    }

    // Atualizar insumo
    @PutMapping("/{id}")
    public ResponseEntity<Insumos> atualizar(@PathVariable Long id, @RequestBody Insumos atualizado) {
        return ResponseEntity.ok(insumosService.atualizar(id, atualizado));
    }

    // Atualizar quantidade total
    @PatchMapping("/{id}/quantidade")
    public ResponseEntity<Insumos> atualizarQuantidade(@PathVariable Long id, @RequestParam int quantidade) {
        return ResponseEntity.ok(insumosService.atualizarQuantidade(id, quantidade));
    }

    // Deletar insumo
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        insumosService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
