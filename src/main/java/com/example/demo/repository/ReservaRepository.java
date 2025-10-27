package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entidade.reserva;

import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<reserva, Long> {

    // Buscar reservas por instrutor
    List<reserva> findByInstrutores_Id_instrutores(Long idInstrutor);

    // Buscar reservas por insumo
    List<reserva> findByInsumo_Id_Insumo(Long idInsumo);

    // Buscar reservas por código de reserva
    List<reserva> findByCodigo_reserva(String codigo);
}
