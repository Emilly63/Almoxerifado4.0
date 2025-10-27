package com.example.demo.controle;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entidade.Localizacao;
import com.example.demo.servico.LocalizacaoService;

import java.util.List;

@RestController
@RequestMapping("/api/localizacoes")
@CrossOrigin(origins = "*")
public class LocalizacaoController {

    private final LocalizacaoService localizacaoService;

    public LocalizacaoController(LocalizacaoService localizacaoService) {
        this.localizacaoService = localizacaoService;
    }

    // Listar todas
    @GetMapping
    public ResponseEntity<List<Localizacao>> listarTodas() {
        return ResponseEntity.ok(localizacaoService.listarTodas());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Localizacao> buscarPorId(@PathVariable Long id) {
        return localizacaoService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por nome
    @GetMapping("/nome/{nome}")
    public ResponseEntity<Localizacao> buscarPorNome(@PathVariable String nome) {
        return localizacaoService.buscarPorNome(nome)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar nova
    @PostMapping
    public ResponseEntity<Localizacao> criar(@RequestBody Localizacao nova) {
        return ResponseEntity.ok(localizacaoService.salvar(nova));
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<Localizacao> atualizar(@PathVariable Long id, @RequestBody Localizacao atualizada) {
        return ResponseEntity.ok(localizacaoService.atualizar(id, atualizada));
    }

    // Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        localizacaoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
