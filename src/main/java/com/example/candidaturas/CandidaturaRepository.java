package com.example.candidaturas;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {

    Page<Candidatura> findByEstado(Estado estado, Pageable pageable);
    @Query("""
        SELECT new com.example.candidaturas.EstadisticaEstado(c.estado, COUNT(c)) from Candidatura c GROUP BY c.estado
        """)
    List<EstadisticaEstado> contarPorEstado();
}