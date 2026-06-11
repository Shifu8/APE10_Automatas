import { CheckCircle2, XCircle } from "lucide-react";
import type { Ejemplo } from "../types/analisis";
import { ejemplosInvalidos, ejemplosValidos } from "../utils/ejemplos";
import { Panel } from "./Panel";

interface ExamplesPanelProps {
  onSelect: (ejemplo: Ejemplo) => void;
}

const ejemplos = Array.from({ length: Math.max(ejemplosValidos.length, ejemplosInvalidos.length) })
  .flatMap((_, index) => [
    ejemplosValidos[index] ? { ...ejemplosValidos[index], tipo: "valida" as const } : null,
    ejemplosInvalidos[index] ? { ...ejemplosInvalidos[index], tipo: "invalida" as const } : null,
  ])
  .filter((ejemplo): ejemplo is Ejemplo & { tipo: "valida" | "invalida" } => Boolean(ejemplo));

export function ExamplesPanel({ onSelect }: ExamplesPanelProps) {
  return (
    <Panel title="Ejemplos" subtitle="Selecciona cualquier secuencia; el color indica si debería pasar o fallar.">
      <div className="examples-list all-examples-list">
        {ejemplos.map((ejemplo) => {
          const esValida = ejemplo.tipo === "valida";
          const Icon = esValida ? CheckCircle2 : XCircle;

          return (
            <button
              key={`${ejemplo.tipo}-${ejemplo.titulo}`}
              type="button"
              onClick={() => onSelect(ejemplo)}
              className={esValida ? "example-item example-valid" : "example-item example-invalid"}
            >
              <span className="example-title-row">
                <span>{ejemplo.titulo}</span>
                <strong className={esValida ? "example-badge valid" : "example-badge invalid"}>
                  <Icon className="h-3.5 w-3.5" />
                  {esValida ? "Válida" : "Inválida"}
                </strong>
              </span>
              <small>{ejemplo.descripcion}</small>
            </button>
          );
        })}
      </div>
    </Panel>
  );
}
