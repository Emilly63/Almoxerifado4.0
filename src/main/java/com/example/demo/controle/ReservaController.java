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

import com.example.demo.entidade.reserva;
import com.example.demo.servico.ReservaService;

@RestController
@RequestMapping("/api/reservas")
@CrossOrigin(origins = "*")
public class ReservaController {

    private final ReservaService reservaService;

    @Autowired
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // Listar todas
    @GetMapping
    public ResponseEntity<List<reserva>> listarTodas() {
        return ResponseEntity.ok(reservaService.listarTodas());
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<reserva> buscarPorId(@PathVariable Long id) {
        return reservaService.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Buscar por instrutor
    @GetMapping("/instrutor/{id}")
    public ResponseEntity<List<reserva>> porInstrutor(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.buscarPorInstrutor(id));
    }

    // Buscar por insumo (ID)
    @GetMapping("/insumo/{id}")
    public ResponseEntity<List<reserva>> porInsumo(@PathVariable Long id) {
        return ResponseEntity.ok(reservaService.buscarPorInsumo(id));
    }

    // Buscar por insumo (nome)
    @GetMapping("/insumo/nome/{nome}")
    public ResponseEntity<List<reserva>> porInsumoNome(@PathVariable String nome) {
        return ResponseEntity.ok(reservaService.buscarPorInsumo(nome));
    }

    // Buscar por código
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<List<reserva>> porCodigo(@PathVariable String codigo) {
        return ResponseEntity.ok(reservaService.buscarPorCodigo(codigo));
    }

    // Criar nova reserva
    @PostMapping
    public ResponseEntity<reserva> criar(@RequestBody reserva r) {
        // JSON deve conter: quantidade, codigo_reserva, instrutores{id}, insumo{id}
        return ResponseEntity.ok(reservaService.criarReserva(r));
    }

    // Atualizar reserva
    @PutMapping("/{id}")
    public ResponseEntity<reserva> atualizar(@PathVariable Long id, @RequestBody reserva r) {
        r.setId_Reserva(id);
        return ResponseEntity.ok(reservaService.atualizarReserva(r));
    }

    // Deletar reserva
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        reservaService.excluirReserva(id);
        return ResponseEntity.noContent().build();
    }
}
