export interface TokenAnalizado {
  lexema: string;
  token: string;
  linea: number;
  columna: number;
}

export interface ErrorAnalisis {
  tipo: string;
  mensaje: string;
  linea: number;
  columna: number;
  lexema: string;
}

export interface ProduccionAplicada {
  codigo: string;
  produccion: string;
  estadoActual: string;
}

export interface NodoArbol {
  nombre: string;
  hijos: NodoArbol[];
}

export interface ReporteGramatica {
  estado: string;
  conflictosShiftReduce: number;
  conflictosReduceReduce: number;
  explicacion: string;
}

export interface AnalisisResponse {
  valido: boolean;
  tokens: TokenAnalizado[];
  erroresLexicos: ErrorAnalisis[];
  erroresSintacticos: ErrorAnalisis[];
  erroresSemanticos: ErrorAnalisis[];
  produccionesAplicadas: ProduccionAplicada[];
  arbol: NodoArbol | null;
  gramaticaAmbigua: boolean;
  reporteGramatica: ReporteGramatica;
}

export interface Ejemplo {
  titulo: string;
  texto: string;
  validoEsperado: boolean;
  descripcion: string;
}
