package com.example.demo.controle;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entidade.Instrutores;
import com.example.demo.servico.InstrutoresService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/instrutores")
@CrossOrigin(origins = "*")
public class InstrutoresController {

    private final InstrutoresService instrutoresService;

    public InstrutoresController(InstrutoresService instrutoresService) {
        this.instrutoresService = instrutoresService;
    }

    // Listar todos
    @GetMapping
    public ResponseEntity<List<Instrutores>> listarTodos() {
        return ResponseEntity.ok(instrutoresService.listarTodos());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Instrutores> buscarPorId(@PathVariable Long id) {
        return instrutoresService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por RA
    @GetMapping("/ra/{ra}")
    public ResponseEntity<Instrutores> buscarPorRa(@PathVariable Integer ra) {
        return instrutoresService.buscarPorRa(ra)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar novo
    @PostMapping
    public ResponseEntity<Instrutores> criar(@RequestBody Instrutores novo) {
        return ResponseEntity.ok(instrutoresService.salvar(novo));
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<Instrutores> atualizar(@PathVariable Long id, @RequestBody Instrutores atualizado) {
        return ResponseEntity.ok(instrutoresService.atualizar(id, atualizado));
    }

    // Deletar
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        instrutoresService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    // Login (autenticação simples)
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> dados) {
        String email = dados.get("email");
        String senha = dados.get("password");

        boolean autenticado = instrutoresService.autenticar(email, senha);

        if (autenticado) {
            return ResponseEntity.ok("Login bem-sucedido!");
        } else {
            return ResponseEntity.status(401).body("Credenciais inválidas.");
        }
    }
}
