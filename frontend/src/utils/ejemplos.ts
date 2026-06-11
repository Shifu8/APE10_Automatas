import type { Ejemplo } from "../types/analisis";

export const ejemplosValidos: Ejemplo[] = [
  {
    titulo: "Receta basica",
    descripcion: "Dos ingredientes y dos pasos consecutivos.",
    validoEsperado: true,
    texto: `INGREDIENT: 200 GRAMS OF Flour;
INGREDIENT: 100 ML OF Water;
STEP 1: ADD Flour;
STEP 2: BOIL Water FOR 5 MINUTES;`,
  },
  {
    titulo: "Solo gramos",
    descripcion: "Ingrediente medido en gramos.",
    validoEsperado: true,
    texto: `INGREDIENT: 50 GRAMS OF Salt;
STEP 1: ADD Salt;`,
  },
  {
    titulo: "Solo mililitros",
    descripcion: "Ingrediente liquido con accion BOIL.",
    validoEsperado: true,
    texto: `INGREDIENT: 250 ML OF Milk;
STEP 1: BOIL Milk FOR 3 MINUTES;`,
  },
  {
    titulo: "Tres ingredientes",
    descripcion: "Lista de ingredientes y pasos extendida.",
    validoEsperado: true,
    texto: `INGREDIENT: 300 GRAMS OF Rice;
INGREDIENT: 500 ML OF Water;
INGREDIENT: 10 GRAMS OF Salt;
STEP 1: ADD Rice;
STEP 2: ADD Salt;
STEP 3: BOIL Water FOR 12 MINUTES;`,
  },
  {
    titulo: "Identificadores compuestos",
    descripcion: "Identificadores alfabeticos compuestos.",
    validoEsperado: true,
    texto: `INGREDIENT: 2 GRAMS OF SeaSalt;
INGREDIENT: 30 ML OF OliveOil;
STEP 1: ADD SeaSalt;
STEP 2: ADD OliveOil;`,
  },
  {
    titulo: "Secuencia larga",
    descripcion: "Pasos consecutivos hasta el tres.",
    validoEsperado: true,
    texto: `INGREDIENT: 100 GRAMS OF Pasta;
INGREDIENT: 700 ML OF Water;
STEP 1: BOIL Water FOR 8 MINUTES;
STEP 2: ADD Pasta;
STEP 3: BOIL Pasta FOR 10 MINUTES;`,
  },
  {
    titulo: "Minutos grandes",
    descripcion: "Valores numericos mayores a un digito.",
    validoEsperado: true,
    texto: `INGREDIENT: 1 ML OF Extract;
STEP 1: BOIL Extract FOR 120 MINUTES;`,
  },
  {
    titulo: "Varias acciones ADD",
    descripcion: "Acciones ADD consecutivas.",
    validoEsperado: true,
    texto: `INGREDIENT: 20 GRAMS OF Sugar;
INGREDIENT: 15 GRAMS OF Cocoa;
STEP 1: ADD Sugar;
STEP 2: ADD Cocoa;`,
  },
  {
    titulo: "Mezcla de unidades",
    descripcion: "Uso de GRAMS y ML.",
    validoEsperado: true,
    texto: `INGREDIENT: 80 GRAMS OF Coffee;
INGREDIENT: 200 ML OF Water;
STEP 1: ADD Coffee;
STEP 2: BOIL Water FOR 4 MINUTES;`,
  },
  {
    titulo: "Receta minima",
    descripcion: "Derivacion minima valida.",
    validoEsperado: true,
    texto: `INGREDIENT: 1 GRAMS OF Yeast;
STEP 1: ADD Yeast;`,
  },
];

export const ejemplosInvalidos: Ejemplo[] = [
  {
    titulo: "Caracter invalido",
    descripcion: "Debe producir error lexico.",
    validoEsperado: false,
    texto: `INGREDIENT: 200 GRAMS OF Flour;
@
STEP 1: ADD Flour;`,
  },
  {
    titulo: "Falta dos puntos",
    descripcion: "Debe indicar que falta ':' despues de INGREDIENT.",
    validoEsperado: false,
    texto: `INGREDIENT 200 GRAMS OF Flour;
STEP 1: ADD Flour;`,
  },
  {
    titulo: "Cantidad cero",
    descripcion: "Debe producir error semantico de cantidad.",
    validoEsperado: false,
    texto: `INGREDIENT: 0 GRAMS OF Flour;
STEP 1: ADD Flour;`,
  },
  {
    titulo: "Paso inicia en cero",
    descripcion: "Debe validar numeracion inicial.",
    validoEsperado: false,
    texto: `INGREDIENT: 100 GRAMS OF Flour;
STEP 0: ADD Flour;`,
  },
  {
    titulo: "Minutos cero",
    descripcion: "Debe validar minutos positivos.",
    validoEsperado: false,
    texto: `INGREDIENT: 300 ML OF Water;
STEP 1: BOIL Water FOR 0 MINUTES;`,
  },
  {
    titulo: "Secuencia no consecutiva",
    descripcion: "Debe detectar salto en la numeracion.",
    validoEsperado: false,
    texto: `INGREDIENT: 100 GRAMS OF Flour;
INGREDIENT: 50 ML OF Water;
STEP 1: ADD Flour;
STEP 2: ADD Water;
STEP 5: ADD Flour;`,
  },
  {
    titulo: "Falta punto y coma",
    descripcion: "Debe indicar que falta ';'.",
    validoEsperado: false,
    texto: `INGREDIENT: 200 GRAMS OF Flour
STEP 1: ADD Flour;`,
  },
  {
    titulo: "Accion incompleta",
    descripcion: "Debe indicar produccion incompleta.",
    validoEsperado: false,
    texto: `INGREDIENT: 200 GRAMS OF Flour;
STEP 1: BOIL Flour FOR MINUTES;`,
  },
  {
    titulo: "Reservada mal usada",
    descripcion: "Debe rechazar palabra reservada en la accion.",
    validoEsperado: false,
    texto: `INGREDIENT: 200 GRAMS OF Flour;
STEP 1: GRAMS Flour;`,
  },
  {
    titulo: "Ingrediente despues de pasos",
    descripcion: "Debe detectar orden incorrecto de declaraciones.",
    validoEsperado: false,
    texto: `INGREDIENT: 200 GRAMS OF Flour;
STEP 1: ADD Flour;
INGREDIENT: 100 ML OF Water;`,
  },
];
