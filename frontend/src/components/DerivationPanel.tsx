import { motion } from "framer-motion";
import type { ProduccionAplicada } from "../types/analisis";
import { Panel } from "./Panel";

interface DerivationPanelProps {
  producciones: ProduccionAplicada[];
}

export function DerivationPanel({ producciones }: DerivationPanelProps) {
  return (
    <Panel title="Proceso de derivación" subtitle="Reducciones registradas durante el análisis CUP." className="min-h-[300px]">
      <div className="derivation-scroll">
        {producciones.map((produccion, indice) => (
          <motion.div
            key={`${produccion.codigo}-${indice}`}
            initial={{ opacity: 0, x: -10 }}
            animate={{ opacity: 1, x: 0 }}
            transition={{ duration: 0.2, delay: Math.min(indice * 0.025, 0.35) }}
            className="derivation-card"
          >
            <div className="derivation-title">
              <span>{produccion.codigo}</span>
              <code>{produccion.produccion}</code>
            </div>
            <p>{produccion.estadoActual}</p>
          </motion.div>
        ))}
        {producciones.length === 0 ? <p className="empty-state">Sin producciones aplicadas.</p> : null}
      </div>
    </Panel>
  );
}
