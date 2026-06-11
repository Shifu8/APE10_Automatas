import type { ErrorAnalisis } from "../types/analisis";
import { Panel } from "./Panel";
import { Badge } from "./ui/badge";

interface ErrorConsoleProps {
  erroresLexicos: ErrorAnalisis[];
  erroresSintacticos: ErrorAnalisis[];
  erroresSemanticos: ErrorAnalisis[];
  valido?: boolean;
}

export function ErrorConsole({
  erroresLexicos,
  erroresSintacticos,
  erroresSemanticos,
  valido,
}: ErrorConsoleProps) {
  const errores = [...erroresLexicos, ...erroresSintacticos, ...erroresSemanticos];

  return (
    <Panel
      title="Consola de errores"
      subtitle="Detalle del primer punto donde falla el análisis."
      action={<Badge tone={errores.length === 0 && valido ? "success" : errores.length > 0 ? "danger" : "neutral"}>{errores.length}</Badge>}
      className="min-h-[300px]"
    >
      <div className="error-scroll">
        {errores.map((error, indice) => (
          <div key={`${error.tipo}-${indice}`} className="error-card">
            <div>
              <span>{error.tipo}</span>
              <small>
                Línea {error.linea}, columna {error.columna}
              </small>
            </div>
            <p>{error.mensaje}</p>
            {error.lexema ? <code>Lexema: {error.lexema}</code> : null}
          </div>
        ))}
        {errores.length === 0 ? (
          <div className="empty-state">
            {valido ? "Análisis completado sin errores." : "Sin errores registrados."}
          </div>
        ) : null}
      </div>
    </Panel>
  );
}
