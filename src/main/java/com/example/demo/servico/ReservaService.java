package com.example.demo.servico;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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

    // Buscar por ID (opcional)
    public Optional<reserva> buscarPorId(Long id) {
        return reservaRepository.findById(id);
    }

    // Buscar reservas por instrutor
    public List<reserva> buscarPorInstrutor(Long idInstrutor) {
        return reservaRepository.findByInstrutores_Id_instrutores(idInstrutor);
    }

    // Buscar reservas por insumo (ID)
    public List<reserva> buscarPorInsumo(Long idInsumo) {
        return reservaRepository.findByInsumo_Id_Insumo(idInsumo);
    }

    // Buscar reservas por insumo (nome)
    public List<reserva> buscarPorInsumo(String nomeInsumo) {
        return reservaRepository.findByInsumo_Nome(nomeInsumo);
    }

    // Buscar reservas por código
    public List<reserva> buscarPorCodigo(String codigo) {
        return reservaRepository.findByCodigo_reserva(codigo);
    }

    // Criar reserva
    public reserva criarReserva(reserva r) {
        r.setData_reserva(LocalDateTime.now());
        return reservaRepository.save(r);
    }

    // Atualizar reserva
    public reserva atualizarReserva(reserva r) {
        return reservaRepository.save(r);
    }

    // Deletar reserva
    public void excluirReserva(Long id) {
        reservaRepository.deleteById(id);
    }
}
