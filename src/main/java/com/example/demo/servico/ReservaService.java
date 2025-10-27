package com.example.demo.servico;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.entidade.reserva;
import com.example.demo.repository.ReservaRepository;

@Service
public class ReservaService {

    private final ReservaRepository reservaRepository;

    @Autowired
    public ReservaService(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    // Listar todas as reservas
    public List<reserva> listarTodas() {
        return reservaRepository.findAll();
    }

    // Buscar reservas por instrutor
    public List<reserva> buscarPorInstrutor(Long idInstrutor) {
        return reservaRepository.findByInstrutores_Id_instrutores(idInstrutor);
    }

    // Buscar reservas por insumo
    public List<reserva> buscarPorInsumo(Long idInsumo) {
        return reservaRepository.findByInsumo_Id_Insumo(idInsumo);
    }

    // Buscar reservas por código
    public List<reserva> buscarPorCodigo(String codigo) {
        return reservaRepository.findByCodigo_reserva(codigo);
    }

    // Criar nova reserva
    public reserva criarReserva(reserva r) {
        r.setData_reserva(LocalDateTime.now()); // define data/hora atual
        return reservaRepository.save(r);
    }

    // Atualizar uma reserva existente
    public reserva atualizarReserva(reserva r) {
        return reservaRepository.save(r);
    }

    // Excluir uma reserva
    public void excluirReserva(Long id) {
        reservaRepository.deleteById(id);
    }
}
