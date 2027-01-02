import { httpResource } from '@angular/common/http';
import { Component, linkedSignal, signal } from '@angular/core';
import { RouterLink } from '@angular/router';
import { Candidatura, Estado, Pagina } from '../candidatura';

@Component({
  imports: [RouterLink],
  selector: 'app-listado',
  styleUrl: './listado.css',
  templateUrl: './listado.html',
})
export class Listado {
  protected readonly filtro = signal<Estado | null>(null);

  // Empieza en 0 y vuelve a 0 cada vez que cambia el filtro
  protected readonly pagina = linkedSignal({ source: this.filtro, computation: () => 0 });

  protected readonly candidaturas = httpResource<Pagina<Candidatura>>(() => {
    const estado = this.filtro();
    return {
      url: '/api/candidaturas',
      params: {
        page: this.pagina(),
        size: 10,
        sort: 'creadaEn,desc',
        ...(estado && { estado }),
      },
    };
  });

  protected anterior(): void {
    this.pagina.update((n) => n - 1);
  }

  protected siguiente(): void {
    this.pagina.update((n) => n + 1);
  }
}
