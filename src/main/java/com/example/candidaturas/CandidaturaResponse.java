package com.example.candidaturas;

import java.time.Instant;
import java.time.LocalDate;

public record CandidaturaResponse(
        Long id,
        String empresa,
        String puesto,
        String url,
        Estado estado,
        LocalDate fechaEnvio,
        String notas,
        Instant creadaEn) {

    public static CandidaturaResponse from(Candidatura c) {
        return new CandidaturaResponse(
                c.getId(),
                c.getEmpresa(),
                c.getPuesto(),
                c.getUrl(),
                c.getEstado(),
                c.getFechaEnvio(),
                c.getNotas(),
                c.getCreadaEn()
        );
    }
}
