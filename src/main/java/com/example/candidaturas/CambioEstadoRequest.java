package com.example.candidaturas;

import jakarta.validation.constraints.NotNull;

public record CambioEstadoRequest(@NotNull Estado estado) {}