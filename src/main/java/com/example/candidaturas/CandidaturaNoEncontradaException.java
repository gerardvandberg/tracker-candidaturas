package com.example.candidaturas;

public class CandidaturaNoEncontradaException extends RuntimeException {
    
    public CandidaturaNoEncontradaException(Long id) {
        super("Candidatura con ID " + id + " no encontrada.");
    }
    
}
