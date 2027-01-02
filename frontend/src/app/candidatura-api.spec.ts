import { provideHttpClient } from '@angular/common/http';
import { HttpTestingController, provideHttpClientTesting } from '@angular/common/http/testing';
import { TestBed } from '@angular/core/testing';
import { CandidaturaRequest } from './candidatura';
import { CandidaturaApi } from './candidatura-api';

describe('CandidaturaApi', () => {
  let service: CandidaturaApi;
  let http: HttpTestingController;

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [provideHttpClient(), provideHttpClientTesting()],
    });
    service = TestBed.inject(CandidaturaApi);
    http = TestBed.inject(HttpTestingController);
  });

  // falla si queda alguna petición que no esperabas
  afterEach(() => http.verify());

  it('obtener pide la candidatura por su id', () => {
    let empresa = '';
    service.obtener(7).subscribe((c) => (empresa = c.empresa));

    const peticion = http.expectOne('/api/candidaturas/7');
    expect(peticion.request.method).toBe('GET');
    peticion.flush({ id: 7, empresa: 'Acme' });

    expect(empresa).toBe('Acme');
  });
  it('crear una candidatura', () => {
    const datos: CandidaturaRequest = { empresa: 'Acme', puesto: 'Dev', estado: 'PENDIENTE' };
    service.crear(datos).subscribe((c) => ({}));

    const peticion = http.expectOne('/api/candidaturas');
    expect(peticion.request.method).toBe('POST');
    expect(peticion.request.body).toEqual(datos);
    peticion.flush({ id: 7, empresa: 'Acme' });
  });
});
