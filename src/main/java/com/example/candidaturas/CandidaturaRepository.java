package com.example.candidaturas;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidaturaRepository extends JpaRepository<Candidatura, Long> {

    Page<Candidatura> findByEstado(Estado estado, Pageable pageable);

}
