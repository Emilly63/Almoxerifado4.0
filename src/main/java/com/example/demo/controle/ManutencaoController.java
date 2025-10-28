package com.example.demo.controle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entidade.Manutencao;
import com.example.demo.servico.ManutencaoService;

@RestController
@RequestMapping("/api/manutencoes")
@CrossOrigin(origins = "*")
public class ManutencaoController {

    private final ManutencaoService manutencaoService;

    @Autowired
    public ManutencaoController(ManutencaoService manutencaoService) {
        this.manutencaoService = manutencaoService;
    }

    // Listar todas
    @GetMapping
    public ResponseEntity<List<Manutencao>> listarTodas() {
        return ResponseEntity.ok(manutencaoService.listarTodas());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Manutencao> buscarPorId(@PathVariable Long id) {
        return manutencaoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por insumo
    @GetMapping("/insumo/{idInsumo}")
    public ResponseEntity<List<Manutencao>> buscarPorInsumo(@PathVariable Long idInsumo) {
        return ResponseEntity.ok(manutencaoService.buscarPorInsumo(idInsumo));
    }

    // Buscar por status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Manutencao>> buscarPorStatus(@PathVariable Manutencao.Status status) {
        return ResponseEntity.ok(manutencaoService.buscarPorStatus(status));
    }

    // Criar manutenção
    @PostMapping
    public ResponseEntity<Manutencao> criar(@RequestBody Manutencao novaManutencao) {
        // JSON deve conter: descricao, data_inicio, data_fim, status e insumo
        return ResponseEntity.ok(manutencaoService.salvar(novaManutencao));
    }

    // Atualizar manutenção
    @PutMapping("/{id}")
    public ResponseEntity<Manutencao> atualizar(@PathVariable Long id, @RequestBody Manutencao dadosAtualizados) {
        return ResponseEntity.ok(manutencaoService.atualizar(id, dadosAtualizados));
    }

    // Deletar manutenção
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        manutencaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
