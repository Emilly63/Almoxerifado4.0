package com.example.demo.controle;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entidade.estoque;
import com.example.demo.servico.EstoqueService;

import java.util.List;

@RestController
@RequestMapping("/api/estoque")
@CrossOrigin(origins = "*") // permite chamadas do tablet e da aplicação web
public class EstoqueController {

    private final EstoqueService estoqueService;

    public EstoqueController(EstoqueService estoqueService) {
        this.estoqueService = estoqueService;
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<estoque>> listarTodos() {
        return ResponseEntity.ok(estoqueService.listarTodos());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<estoque> buscarPorId(@PathVariable Long id) {
        return estoqueService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar novo
    @PostMapping
    public ResponseEntity<estoque> criar(@RequestBody estoque novoEstoque) {
        return ResponseEntity.ok(estoqueService.salvar(novoEstoque));
    }

    // Atualizar completo
    @PutMapping("/{id}")
    public ResponseEntity<estoque> atualizar(@PathVariable Long id, @RequestBody estoque atualizado) {
        return ResponseEntity.ok(estoqueService.atualizar(id, atualizado));
    }

    // Atualizar quantidade (para retirada ou devolução)
    @PatchMapping("/{id}/quantidade")
    public ResponseEntity<estoque> atualizarQuantidade(@PathVariable Long id, @RequestParam int quantidade) {
        return ResponseEntity.ok(estoqueService.atualizarQuantidade(id, quantidade));
    }

    // Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        estoqueService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // Listar itens abaixo do mínimo
    @GetMapping("/alerta")
    public ResponseEntity<List<estoque>> listarItensAbaixoDoMinimo() {
        return ResponseEntity.ok(estoqueService.listarItensAbaixoDoMinimo());
    }
}
