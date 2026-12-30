package com.example.candidaturas;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class CandidaturaServiceTest {

    @Mock
    private CandidaturaRepository repository;

    @InjectMocks
    private CandidaturaService service;

    @Test
    void cambiarEstado_siExiste_actualizaElEstado() {
        // Preparar
        Candidatura candidatura = new Candidatura("Acme", "Backend", Estado.ENVIADA);
        when(repository.findById(1L)).thenReturn(Optional.of(candidatura));

        // Ejecutar
        CandidaturaResponse respuesta = service.cambiarEstado(1L, Estado.ENTREVISTA);

        // Comprobar
        assertThat(respuesta.estado()).isEqualTo(Estado.ENTREVISTA);
    }
    @Test
    void borrar_siNoExiste_lanzaExcepcion() {
        // Preparar
        when(repository.findById(1L)).thenReturn(Optional.empty());

        // Ejecutar y comprobar
        assertThatThrownBy(() -> service.borrar(1L))
                .isInstanceOf(CandidaturaNoEncontradaException.class)
                .hasMessage("Candidatura con ID 1 no encontrada.");
        verify(repository, never()).delete(any());
    }
    @Test
    void estadisticas_rellenaConCerosParaEstadosSinCandidaturas() {
        // Preparar
        when(repository.contarPorEstado()).thenReturn(List.of(
                new EstadisticaEstado(Estado.ENVIADA, 5L),
                new EstadisticaEstado(Estado.RECHAZADA, 2L)
        ));

        // Ejecutar
        Map<Estado, Long> estadisticas = service.estadisticas();

        // Comprobar
        assertThat(estadisticas).containsExactlyInAnyOrderEntriesOf(Map.of(
                Estado.PENDIENTE, 0L,
                Estado.ENVIADA, 5L,
                Estado.ENTREVISTA, 0L,
                Estado.OFERTA, 0L,
                Estado.RECHAZADA, 2L
        ));
    }
}