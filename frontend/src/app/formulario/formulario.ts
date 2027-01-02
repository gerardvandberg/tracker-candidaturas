import { Component, inject, input, signal } from '@angular/core';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { CandidaturaApi } from '../candidatura-api';
import { Router, RouterLink } from '@angular/router';
import { CandidaturaRequest, ESTADOS, Estado } from '../candidatura';

@Component({
  imports: [ReactiveFormsModule, RouterLink],
  selector: 'app-formulario',
  styleUrl: './formulario.css',
  templateUrl: './formulario.html',
})
export class Formulario {
  private readonly fb = inject(NonNullableFormBuilder);
  private readonly candidaturaApi = inject(CandidaturaApi);
  private readonly router = inject(Router);

  protected readonly estados = ESTADOS;
  protected readonly enviando = signal(false);
  protected readonly error = signal('');
  readonly id = input<string>();

  protected readonly form = this.fb.group({
    empresa: ['', [Validators.required, Validators.pattern(/\S/), Validators.maxLength(255)]],
    puesto: ['', [Validators.required, Validators.pattern(/\S/), Validators.maxLength(255)]],
    url: [''],
    estado: this.fb.control<Estado>('PENDIENTE'),
    fechaEnvio: [''],
    notas: [''],
  });
  ngOnInit() {
    const id = this.id();
    if (id) {
      this.candidaturaApi.obtener(Number(id)).subscribe({
        next: (c) => {
          this.form.patchValue({
            ...c,
            url: c.url || '',
            fechaEnvio: c.fechaEnvio || '',
            notas: c.notas || '',
          });
        },
        error: (err) => {
          console.error(err);
          this.error.set('Error al cargar la candidatura');
        },
      });
    }
  }
  protected guardar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.enviando.set(true);
    this.error.set('');
    const valores = this.form.getRawValue();
    const datos: CandidaturaRequest = {
      ...valores,
      url: valores.url || null,
      fechaEnvio: valores.fechaEnvio || null,
      notas: valores.notas || null,
    };

    const id = this.id();
    const peticion = id
      ? this.candidaturaApi.actualizar(Number(id), datos)
      : this.candidaturaApi.crear(datos);

    peticion.subscribe({
      next: () => {
        this.router.navigate(['/']);
      },
      error: (err) => {
        console.error(err);
        this.error.set('Error al guardar la candidatura');
        this.enviando.set(false);
      },
    });
  }
}
