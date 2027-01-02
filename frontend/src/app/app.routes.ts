import { Routes } from '@angular/router';
import { Formulario } from './formulario/formulario';
import { Listado } from './listado/listado';

export const routes: Routes = [
  { path: '', component: Listado },
  { path: 'nueva', component: Formulario },
  { path: ':id/editar', component: Formulario },
];
