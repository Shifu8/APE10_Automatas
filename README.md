# APE 10 Autómatas - Motor de Derivación CFG

Proyecto completo para la práctica APE 10 de Teoría de Autómatas y Computabilidad Avanzada de la Universidad Nacional de Loja.

El sistema implementa un motor de derivación para una gramática libre de contexto de recetas. Incluye análisis léxico con JFlex, análisis sintáctico con CUP, validaciones semánticas, árbol de derivación real, reporte de conflictos y una interfaz web moderna con React.

## Arquitectura

```text
backend/
  src/main/jflex/Lexer.flex
  src/main/cup/Parser.cup
  src/main/java/ec/edu/unl/automatas/
    controller/
    dto/
    model/
    service/
    config/

frontend/
  src/
    components/
    components/ui/
    hooks/
    pages/
    services/
    types/
    utils/
```

## Tecnologias

Backend:

- Java 21
- Maven
- Spring Boot 3
- JFlex
- CUP
- Sin base de datos

Frontend:

- React
- Vite
- Tailwind CSS
- Componentes estilo shadcn/ui
- Framer Motion

## Gramatica implementada

Símbolo inicial:

```text
Receta
```

Producciones:

```text
P1:  Receta -> ListaIngredientes ListaPasos
P2:  ListaIngredientes -> ListaIngredientes Ingrediente
P3:  ListaIngredientes -> Ingrediente
P4:  Ingrediente -> INGREDIENT : NUMERO GRAMS OF IDENTIFICADOR ;
P5:  Ingrediente -> INGREDIENT : NUMERO ML OF IDENTIFICADOR ;
P6:  ListaPasos -> ListaPasos Paso
P7:  ListaPasos -> Paso
P8:  Paso -> STEP NUMERO : Accion ;
P9:  Accion -> BOIL IDENTIFICADOR FOR NUMERO MINUTES
P10: Accion -> ADD IDENTIFICADOR
```

CUP construye nodos `NodoArbol` durante cada reducción y registra las producciones aplicadas para visualizarlas en el frontend.

## API REST

### POST `/api/analizar`

Entrada:

```json
{
  "texto": "INGREDIENT: 200 GRAMS OF Flour;\nSTEP 1: ADD Flour;"
}
```

Salida:

```json
{
  "valido": true,
  "tokens": [],
  "erroresLexicos": [],
  "erroresSintacticos": [],
  "erroresSemanticos": [],
  "produccionesAplicadas": [],
  "arbol": {},
  "gramaticaAmbigua": false,
  "reporteGramatica": {
    "estado": "Gramatica libre de conflictos",
    "conflictosShiftReduce": 0,
    "conflictosReduceReduce": 0,
    "explicacion": "La gramatica fue generada con CUP esperando cero conflictos shift/reduce y cero conflictos reduce/reduce."
  }
}
```

### GET `/api/ejemplos`

Devuelve 10 ejemplos válidos y 10 inválidos.

## Validaciones

Lexicas:

- Palabras reservadas
- Numeros
- Identificadores
- Simbolos `:` y `;`
- Errores para caracteres como `@`, `#`, `$`

Sintácticas:

- Falta de `:`
- Falta de `;`
- Orden incorrecto de tokens
- Palabras reservadas mal utilizadas
- Producciones incompletas

Semánticas:

- Cantidades mayores que cero
- Numeracion de pasos iniciando en 1
- Minutos mayores que cero
- Secuencia de pasos consecutiva

## Ejecución

### Backend

```bash
cd backend
mvn spring-boot:run
```

El backend queda disponible en:

```text
http://localhost:8080
```

### Frontend

```bash
cd frontend
npm install
npm run dev
```

La interfaz queda disponible en:

```text
http://localhost:5173
```

Si el backend usa otra URL, crear `frontend/.env`:

```text
VITE_API_URL=http://localhost:8080/api
```

## Pruebas

Backend:

```bash
cd backend
mvn test
```

Frontend:

```bash
cd frontend
npm run build
```

## Conflictos de gramatica

El plugin de CUP se ejecuta en Maven con `expectedConflicts=0`. La generación actual reporta:

```text
0 conflicts detected
```

Por eso la API expone:

```text
Gramática libre de conflictos
Shift/Reduce: 0
Reduce/Reduce: 0
```
