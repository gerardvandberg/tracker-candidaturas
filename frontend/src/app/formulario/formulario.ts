import { Component, inject, signal } from '@angular/core';
import { NonNullableFormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { CandidaturaApi } from '../candidatura-api';
import { Router, RouterLink } from '@angular/router';
import { ESTADOS, Estado } from '../candidatura';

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

  protected readonly form = this.fb.group({
    empresa: ['', [Validators.required, Validators.pattern(/\S/), Validators.maxLength(255)]],
    puesto: ['', [Validators.required, Validators.pattern(/\S/), Validators.maxLength(255)]],
    url: [''],
    estado: this.fb.control<Estado>('PENDIENTE'),
    fechaEnvio: [''],
    notas: [''],
  });
  protected guardar(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }
    this.enviando.set(true);
    this.error.set('');
    const valores = this.form.getRawValue();
    this.candidaturaApi
      .crear({
        ...valores,
        url: valores.url || null,
        fechaEnvio: valores.fechaEnvio || null,
        notas: valores.notas || null,
      })
      .subscribe({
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
