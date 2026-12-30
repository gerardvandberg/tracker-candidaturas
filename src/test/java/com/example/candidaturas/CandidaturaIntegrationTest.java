package com.example.candidaturas;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.patch;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@Import(TestcontainersConfiguration.class)
class CandidaturaIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CandidaturaRepository repository;

    @BeforeEach
    void limpiar() {
        repository.deleteAll();
    }

    @Test
    void crear_guardaLaCandidaturaEnPostgres() throws Exception {
        mockMvc.perform(post("/api/candidaturas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"empresa": "Acme", "puesto": "Backend", "estado": "ENVIADA"}
                                """))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNumber());

        List<Candidatura> guardadas = repository.findAll();
        assertThat(guardadas).hasSize(1);
        assertThat(guardadas.get(0).getEmpresa()).isEqualTo("Acme");
    }
    @Test
    void cambiarEstado_guardaElCambio() throws Exception {
        Candidatura candidatura = new Candidatura("Acme", "Backend", Estado.ENVIADA);
        candidatura = repository.save(candidatura);

        mockMvc.perform(patch("/api/candidaturas/" + candidatura.getId() + "/estado")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                                {"estado": "ENTREVISTA"}
                                """))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.estado").value("ENTREVISTA"));

        Candidatura actualizada = repository.findById(candidatura.getId()).orElseThrow();
        assertThat(actualizada.getEstado()).isEqualTo(Estado.ENTREVISTA);
    }
    @Test
    void estadisticas_cuentaPorEstado() throws Exception {
        repository.save(new Candidatura("Acme", "Backend", Estado.ENVIADA));
        repository.save(new Candidatura("Globex", "Frontend", Estado.ENVIADA));
        repository.save(new Candidatura("Initech", "DevOps", Estado.OFERTA));

        mockMvc.perform(get("/api/candidaturas/estadisticas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.ENVIADA").value(2))
                .andExpect(jsonPath("$.ENTREVISTA").value(0))
                .andExpect(jsonPath("$.OFERTA").value(1));
    }
}