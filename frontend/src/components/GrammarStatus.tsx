import type { ReporteGramatica } from "../types/analisis";
import { Badge } from "./ui/badge";

interface GrammarStatusProps {
  reporte?: ReporteGramatica;
  ambigua?: boolean;
}

const reporteInicial: ReporteGramatica = {
  estado: "Gramática libre de conflictos",
  conflictosShiftReduce: 0,
  conflictosReduceReduce: 0,
  explicacion: "CUP se configura con cero conflictos esperados.",
};

export function GrammarStatus({ reporte = reporteInicial, ambigua = false }: GrammarStatusProps) {
  return (
    <div className="flex flex-wrap items-center gap-2">
      <Badge tone={ambigua ? "danger" : "success"}>{reporte.estado}</Badge>
      <Badge tone="neutral">S/R {reporte.conflictosShiftReduce}</Badge>
      <Badge tone="neutral">R/R {reporte.conflictosReduceReduce}</Badge>
    </div>
  );
}
