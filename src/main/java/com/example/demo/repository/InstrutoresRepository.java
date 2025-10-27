package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.demo.entidade.Instrutores;

import java.util.Optional;

@Repository
public interface InstrutoresRepository extends JpaRepository<Instrutores, Long> {

    // Buscar por RA
    Optional<Instrutores> findByRa(Integer ra);

    // Buscar por email (ex: login)
    Optional<Instrutores> findByEmail(String email);
}
