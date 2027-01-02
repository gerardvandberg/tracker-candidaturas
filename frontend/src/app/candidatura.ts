export const ESTADOS = ['PENDIENTE', 'ENVIADA', 'ENTREVISTA', 'OFERTA', 'RECHAZADA'] as const;

export type Estado = (typeof ESTADOS)[number];

export interface Candidatura {
  id: number;
  empresa: string;
  puesto: string;
  url: string | null;
  estado: Estado;
  fechaEnvio: string | null;
  notas: string | null;
  creadaEn: string;
}

export interface CandidaturaRequest {
  empresa: string;
  puesto: string;
  url?: string | null;
  estado: Estado;
  fechaEnvio?: string | null;
  notas?: string | null;
}

export interface CambioEstadoRequest {
  estado: Estado;
}

export interface Pagina<T> {
  content: T[];
  page: {
    size: number;
    /** Empieza en 0 */
    number: number;
    totalElements: number;
    totalPages: number;
  };
}

export type Estadisticas = Record<Estado, number>;
