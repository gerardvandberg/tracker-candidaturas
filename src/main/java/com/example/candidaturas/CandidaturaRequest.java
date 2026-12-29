package com.example.candidaturas;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CandidaturaRequest(
        @NotBlank @Size(max = 255) String empresa,
        @NotBlank @Size(max = 255) String puesto,
        String url,
        @NotNull Estado estado,
        LocalDate fechaEnvio,
        String notas) {

        }
