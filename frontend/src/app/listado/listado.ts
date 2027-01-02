import { httpResource } from '@angular/common/http';
import { Component } from '@angular/core';
import { Candidatura, Pagina } from '../candidatura';

@Component({
  imports: [],
  selector: 'app-listado',
  styleUrl: './listado.css',
  templateUrl: './listado.html',
})
export class Listado {
  protected readonly candidaturas = httpResource<Pagina<Candidatura>>(() => '/api/candidaturas');
}
