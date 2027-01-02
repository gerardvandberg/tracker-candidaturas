import { HttpClient } from '@angular/common/http';
import { inject, Service } from '@angular/core';
import { Observable } from 'rxjs';
import { Candidatura, CandidaturaRequest } from './candidatura';

@Service()
export class CandidaturaApi {
  private readonly http = inject(HttpClient);
  obtener(id: number): Observable<Candidatura> {
    return this.http.get<Candidatura>(`/api/candidaturas/${id}`);
  }
  crear(datos: CandidaturaRequest): Observable<Candidatura> {
    return this.http.post<Candidatura>('/api/candidaturas', datos);
  }
  actualizar(id: number, datos: CandidaturaRequest): Observable<Candidatura> {
    return this.http.put<Candidatura>(`/api/candidaturas/${id}`, datos);
  }
}
