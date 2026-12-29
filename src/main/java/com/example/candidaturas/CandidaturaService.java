package com.example.candidaturas;

import java.util.EnumMap;
import java.util.Map;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Transactional(readOnly = true)
public class CandidaturaService {
    private final CandidaturaRepository repository;

    public CandidaturaService(CandidaturaRepository repository) {
        this.repository = repository;
    }

    public CandidaturaResponse obtener(Long id){
        return CandidaturaResponse.from(buscar(id));
    }
    @Transactional
    public CandidaturaResponse cambiarEstado(Long id, Estado nuevoEstado) {
        Candidatura candidatura = buscar(id);
        candidatura.setEstado(nuevoEstado);
        return CandidaturaResponse.from(candidatura);
    }
    private Candidatura buscar(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new CandidaturaNoEncontradaException(id));
    }
  public Map<Estado, Long> estadisticas() {
    Map<Estado, Long> resultado = new EnumMap<>(Estado.class);

    for (Estado estado : Estado.values()) {
        resultado.put(estado, 0L);
    }
    for (EstadisticaEstado fila : repository.contarPorEstado()) {
        resultado.put(fila.estado(), fila.total());
    }

    return resultado;
}
    @Transactional
    public CandidaturaResponse crear(CandidaturaRequest request) {
        Candidatura candidatura = new Candidatura(request.empresa(), request.puesto(), request.estado());
        candidatura.setUrl(request.url());
        candidatura.setFechaEnvio(request.fechaEnvio());
        candidatura.setNotas(request.notas());
        repository.save(candidatura);
        return CandidaturaResponse.from(candidatura);
    }
    @Transactional
    public void borrar(Long id) {
        Candidatura candidatura = buscar(id);
        repository.delete(candidatura);
    }
    @Transactional
    public CandidaturaResponse actualizar(Long id, CandidaturaRequest request) {
        Candidatura candidatura = buscar(id);
        candidatura.setEmpresa(request.empresa());
        candidatura.setPuesto(request.puesto());
        candidatura.setUrl(request.url());
        candidatura.setEstado(request.estado());
        candidatura.setFechaEnvio(request.fechaEnvio());
        candidatura.setNotas(request.notas());
        return CandidaturaResponse.from(candidatura);
    }
    public Page<CandidaturaResponse> listar(Estado estado, Pageable pageable) {
        Page<Candidatura> candidaturas;
        if (estado != null) {
            candidaturas = repository.findByEstado(estado, pageable);
        } else {
            candidaturas = repository.findAll(pageable);
        }
        return candidaturas.map(CandidaturaResponse::from);
    }

}
