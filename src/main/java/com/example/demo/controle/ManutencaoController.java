package com.example.demo.controle;

import com.example.demo.entidade.Manutencao;

import com.example.demo.servico.ManutencaoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("/api/manutencoes")
@CrossOrigin(origins = "*") // Aqui estou permitindo acesso do front (tabela/web app) //fda q vou ter q tentar fazer esse movService aqui, fé
public class ManutencaoController {   // Olha pega esse modelo aqui que assim que acabar te ajudo. deuuuuu vou ir la te ajudar amem. vc ta fzndo o servico?
    @Autowired
    private final ManutencaoService manutencaoService;

    @Autowired
    public ManutencaoController(ManutencaoService manutencaoService) {
        this.manutencaoService = manutencaoService;
    }

    @GetMapping
    public ResponseEntity<List<Manutencao>> listarTodas() {
        return ResponseEntity.ok(manutencaoService.listarTodas());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Manutencao> buscarPorId(@PathVariable Long id) {
        return manutencaoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    @PostMapping
    public ResponseEntity<Manutencao> criar(@RequestBody Manutencao novaManutencao) {
        return ResponseEntity.ok(manutencaoService.salvar(novaManutencao));
    }
    @PutMapping("/{id}")
    public ResponseEntity<Manutencao> atualizar(@PathVariable Long id, @RequestBody Manutencao dadosAtualizados) {
        return ResponseEntity.ok(manutencaoService.atualizar(id, dadosAtualizados));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        manutencaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Manutencao>> buscarPorStatus(@PathVariable Manutencao.Status status) {
        return ResponseEntity.ok(manutencaoService.buscarPorStatus(status));
    }
    @GetMapping("/insumo/{idInsumo}")
    public ResponseEntity<List<Manutencao>> buscarPorInsumo(@PathVariable Long idInsumo) {
        return ResponseEntity.ok(manutencaoService.buscarPorInsumo(idInsumo));
    }
}
