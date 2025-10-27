package com.example.demo.controle;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entidade.movimentacao;
import com.example.demo.servico.MovimentacaoService;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
@RequestMapping("/api/insumos")
@CrossOrigin(origins = "*") // Permite acesso do front-end 
public class MovimentacaoController {

    private final MovimentacaoService movimentacaoService;

    public MovimentacaoController(MovimentacaoService movimentacaoService) {
        this.movimentacaoService = movimentacaoService;
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<movimentacao>> listarTodos() {
        return ResponseEntity.ok(movimentacaoService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<movimentacao> buscarPorId(@PathVariable Integer id) {
        return movimentacaoService.buscarPorId(id) //ata achei rs
                .map(ResponseEntity::ok) //amem deus amem
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<movimentacao> criar(@RequestBody movimentacao novaMovimentacao) {
        return ResponseEntity.ok(movimentacaoService.salvar(novaMovimentacao));
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<movimentacao> atualizar(@PathVariable Integer id, @RequestBody movimentacao dadosAtualizados) {
        return ResponseEntity.ok(movimentacaoService.atualizar(id, dadosAtualizados));
        
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Integer id) {
        movimentacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/Instrutor/{idInstrutor}") 
    public ResponseEntity<List<movimentacao>> buscarPorInstrutor(@PathVariable Long idInstrutor) {
        return ResponseEntity.ok(movimentacaoService.buscarPorInstrutor(idInstrutor)); //Tecnology :0
    }
    
    @GetMapping("/Insumo/{idInsumo}")
    public ResponseEntity<List<movimentacao>> buscarPorInsumo(@PathVariable Long idInsumo) {
        return ResponseEntity.ok(movimentacaoService.buscarPorInsumo(idInsumo)); //Tecnology :0
    }

    @GetMapping("/Tipo/{Tipo}")
    public ResponseEntity<List<movimentacao>> buscarPorTipo(@PathVariable movimentacao.TipoMovimentacao tipo) {
        return ResponseEntity.ok(movimentacaoService.buscarPorTipo(tipo)); //Tecnology :0
    }
} 