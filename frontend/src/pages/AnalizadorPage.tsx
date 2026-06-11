import { motion } from "framer-motion";
import { Loader2, Play, Trash2 } from "lucide-react";
import { useState } from "react";
import { DerivationPanel } from "../components/DerivationPanel";
import { ErrorConsole } from "../components/ErrorConsole";
import { ExamplesPanel } from "../components/ExamplesPanel";
import { GrammarStatus } from "../components/GrammarStatus";
import { Panel } from "../components/Panel";
import { TokenTable, type TokenTableRow } from "../components/TokenTable";
import { TreeViewer } from "../components/TreeViewer";
import { Button } from "../components/ui/button";
import { Textarea } from "../components/ui/textarea";
import { analizarTexto } from "../services/api";
import type { AnalisisResponse, Ejemplo, ErrorAnalisis } from "../types/analisis";
import { ejemplosValidos } from "../utils/ejemplos";

export function AnalizadorPage() {
  const [texto, setTexto] = useState(ejemplosValidos[0].texto);
  const [resultado, setResultado] = useState<AnalisisResponse | null>(null);
  const [cargando, setCargando] = useState(false);
  const [errorSistema, setErrorSistema] = useState<ErrorAnalisis | null>(null);
  const filasTokens = construirFilasTokens(resultado, errorSistema);

  async function analizar() {
    setCargando(true);
    setErrorSistema(null);
    try {
      const respuesta = await analizarTexto(texto);
      setResultado(respuesta);
    } catch (error) {
      setResultado(null);
      setErrorSistema({
        tipo: "SISTEMA",
        mensaje: error instanceof Error ? error.message : "No fue posible conectar con el backend.",
        linea: 0,
        columna: 0,
        lexema: "",
      });
    } finally {
      setCargando(false);
    }
  }

  function limpiar() {
    setTexto("");
    setResultado(null);
    setErrorSistema(null);
  }

  function cargarEjemplo(ejemplo: Ejemplo = ejemplosValidos[0]) {
    setTexto(ejemplo.texto);
    setResultado(null);
    setErrorSistema(null);
  }

  const erroresSemanticos = [
    ...(resultado?.erroresSemanticos ?? []),
    ...(errorSistema ? [errorSistema] : []),
  ];

  return (
    <main className="app-shell min-h-screen px-4 py-5 sm:px-6 lg:px-8">
      <motion.div
        initial={{ opacity: 0.94, y: 6 }}
        animate={{ opacity: 1, y: 0 }}
        transition={{ duration: 0.25 }}
        className="mx-auto max-w-[1480px]"
      >
        <header className="hero-stage mb-5">
          <div className="hero-copy">
            <p className="hero-kicker">Universidad Nacional de Loja</p>
            <h1>Motor de Derivación CFG</h1>
            <p>Análisis léxico, sintáctico, semántico y árbol de derivación para recetas CFG.</p>
            <p className="hero-authors">Autores: Brandon, Cale y Ludeña</p>
            <GrammarStatus reporte={resultado?.reporteGramatica} ambigua={resultado?.gramaticaAmbigua} />
          </div>
        </header>

        <div className="workspace-grid grid gap-4 xl:grid-cols-[minmax(340px,0.86fr)_minmax(620px,1.35fr)]">
          <div className="space-y-4">
            <Panel title="Entrada" subtitle="Escribe una receta o selecciona un ejemplo de abajo.">
              <Textarea value={texto} onChange={(evento) => setTexto(evento.target.value)} spellCheck={false} />
              <div className="mt-3 flex flex-wrap gap-2">
                <Button type="button" onClick={analizar} disabled={cargando} className="action-button analyze-button">
                  {cargando ? <Loader2 className="h-4 w-4 animate-spin" /> : <Play className="h-4 w-4" />}
                  Analizar
                </Button>
                <Button type="button" variant="secondary" onClick={limpiar} className="action-button clear-button">
                  <Trash2 className="h-4 w-4" />
                  Limpiar
                </Button>
              </div>
            </Panel>
            <ExamplesPanel onSelect={cargarEjemplo} />
          </div>

          <div className="grid gap-4">
            <div className="grid gap-4 lg:grid-cols-2">
              <TokenTable tokens={filasTokens} total={filasTokens.length} />
              <TreeViewer arbol={resultado?.arbol ?? null} />
            </div>
            <div className="grid gap-4 lg:grid-cols-2">
              <DerivationPanel producciones={resultado?.produccionesAplicadas ?? []} />
              <ErrorConsole
                erroresLexicos={resultado?.erroresLexicos ?? []}
                erroresSintacticos={resultado?.erroresSintacticos ?? []}
                erroresSemanticos={erroresSemanticos}
                valido={resultado?.valido}
              />
            </div>
          </div>
        </div>
      </motion.div>
    </main>
  );
}

function construirFilasTokens(resultado: AnalisisResponse | null, errorSistema: ErrorAnalisis | null): TokenTableRow[] {
  if (!resultado) {
    return [];
  }

  const filas: TokenTableRow[] = resultado.tokens.map((token) => ({
    lexema: token.lexema,
    token: token.token,
    linea: token.linea,
    columna: token.columna,
  }));

  const errores = [
    ...resultado.erroresLexicos,
    ...resultado.erroresSintacticos,
    ...resultado.erroresSemanticos,
    ...(errorSistema ? [errorSistema] : []),
  ].filter((error) => error.linea > 0);

  const primerError = errores
    .slice()
    .sort((a, b) => a.linea - b.linea || a.columna - b.columna)[0];

  if (!primerError) {
    return filas;
  }

  {
    const error = primerError;
    const indice = filas.findIndex((fila) =>
      fila.linea === error.linea
      && fila.columna === error.columna
      && (fila.lexema === error.lexema || error.lexema === "EOF")
    );

    const diagnostico = {
      incorrecto: true,
      tipoError: error.tipo,
      diagnostico: error.mensaje,
    };

    if (indice >= 0) {
      filas[indice] = { ...filas[indice], ...diagnostico };
      return filas.slice(0, indice + 1);
    }

    const filaError: TokenTableRow = {
      lexema: error.lexema,
      token: error.tipo === "LEXICO" ? "ERROR_LEXICO" : "ERROR",
      linea: error.linea,
      columna: error.columna,
      ...diagnostico,
    };

    const antesDelError = filas.filter((fila) =>
      fila.linea < error.linea || (fila.linea === error.linea && fila.columna < error.columna)
    );

    return [...antesDelError, filaError];
  }
}
