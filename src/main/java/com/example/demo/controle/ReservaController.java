package com.example.demo.controle;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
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
public class ReservaController {

    private final ReservaService reservaService;

    @Autowired
    public ReservaController(ReservaService reservaService) {
        this.reservaService = reservaService;
    }

    // Aqui vai listar todas as reservas
    @GetMapping
    public List<reserva> listarTodas() {
        return reservaService.listarTodas();
    }

    // Neste ele vai buscar reservas por instrutor
    @GetMapping("/instrutor/{id}")
    public List<reserva> porInstrutor(@PathVariable Long id) {
        return reservaService.buscarPorInstrutor(id);
    }

    // Aqui buscar reservas por insumo
    @GetMapping("/insumo/{id}")
    public List<reserva> porInsumo(@PathVariable Long id) {
        return reservaService.buscarPorInsumo(id);
    }

    // Buscar reservas por código
    @GetMapping("/codigo/{codigo}")
    public List<reserva> porCodigo(@PathVariable String codigo) {
        return reservaService.buscarPorCodigo(codigo);
    }

    // Esse e para criar nova reserva
    @PostMapping
    public reserva criar(@RequestBody reserva r) {
        return reservaService.criarReserva(r);
    }

    // E atualizar reserva
    @PutMapping("/{id}")
    public reserva atualizar(@PathVariable Long id, @RequestBody reserva r) {
        r.setId_Reserva(id);
        return reservaService.atualizarReserva(r);
    }

    // Opção de xcluir reserva
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id) {
        reservaService.excluirReserva(id);
    }
}
