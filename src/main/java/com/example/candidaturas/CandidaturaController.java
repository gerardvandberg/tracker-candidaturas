package com.example.candidaturas;

import java.net.URI;
import java.util.Map;

import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/candidaturas")
public class CandidaturaController {

    private final CandidaturaService service;
    CandidaturaController(CandidaturaService service) {
        this.service = service;
    }

    // constructor, igual que en el servicio

    @PostMapping
    public ResponseEntity<CandidaturaResponse> crear(@Valid @RequestBody CandidaturaRequest request) {
        CandidaturaResponse creada = service.crear(request);
        URI location = URI.create("/api/candidaturas/" + creada.id());
        return ResponseEntity.created(location).body(creada);
    }

    @GetMapping
    public PagedModel<CandidaturaResponse> listar(
            @RequestParam(required = false) Estado estado,
            @PageableDefault(size = 20) Pageable pageable) {
        return new PagedModel<>(service.listar(estado, pageable));
    }
    @GetMapping("/{id}")
    public ResponseEntity<CandidaturaResponse> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(service.obtener(id));
    }
    @GetMapping("/estadisticas")
    public ResponseEntity<Map<Estado, Long>> estadisticas() {
        return ResponseEntity.ok(service.estadisticas());
    }
    @PutMapping("/{id}")
    public ResponseEntity<CandidaturaResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CandidaturaRequest request) {
        return ResponseEntity.ok(service.actualizar(id, request));
    
    }
    @PatchMapping("/{id}/estado")
    public ResponseEntity<CandidaturaResponse> cambiarEstado(@PathVariable Long id, @Valid @RequestBody CambioEstadoRequest request) {
        return ResponseEntity.ok(service.cambiarEstado(id, request.estado()));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> borrar(@PathVariable Long id) {
        service.borrar(id);
        return ResponseEntity.noContent().build();
    }
}