package com.example.candidaturas;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(CandidaturaController.class)
class CandidaturaControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CandidaturaService service;

    @Test
    void crear_conDatosValidos_devuelve201() throws Exception {
        when(service.crear(any())).thenReturn(new CandidaturaResponse(
                1L, "Acme", "Backend", null, Estado.ENVIADA, null, null, Instant.now()));

        mockMvc.perform(post("/api/candidaturas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"empresa": "Acme", "puesto": "Backend", "estado": "ENVIADA"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(header().string("Location", "/api/candidaturas/1"))
                .andExpect(jsonPath("$.empresa").value("Acme"));
    }
    @Test
    void crear_sinEmpresa_devuelve400() throws Exception {
        mockMvc.perform(post("/api/candidaturas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"puesto": "Backend", "estado": "ENVIADA"}
                                """))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.errores.empresa").exists());

        verify(service, never()).crear(any());
    }
    @Test
    void obtener_siNoExiste_devuelve404() throws Exception {
        when(service.obtener(1L)).thenThrow(new CandidaturaNoEncontradaException(1L));
        mockMvc.perform(get("/api/candidaturas/1"))
                .andExpect(status().isNotFound()).andExpect(jsonPath("$.detail").value("Candidatura con ID 1 no encontrada."));
    }
    @Test
    void cambiarEstado_conEstadoInventado_devuelve400() throws Exception {
        mockMvc.perform(patch("/api/candidaturas/1/estado")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"estado": "INVENTADO"}
                                """))
                .andExpect(status().isBadRequest());
        verify(service, never()).cambiarEstado(any(), any());
    }
}