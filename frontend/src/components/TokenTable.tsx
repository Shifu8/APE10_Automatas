import { motion } from "framer-motion";
import { Fragment } from "react";
import { Panel } from "./Panel";
import { Badge } from "./ui/badge";

export interface TokenTableRow {
  lexema: string;
  token: string;
  linea: number;
  columna: number;
  incorrecto?: boolean;
  tipoError?: string;
  diagnostico?: string;
}

interface TokenTableProps {
  tokens: TokenTableRow[];
  total: number;
}

export function TokenTable({ tokens, total }: TokenTableProps) {
  const hayError = tokens.some((token) => token.incorrecto);

  return (
    <Panel
      title="Tabla de tokens"
      subtitle="El token problemático queda resaltado con su diagnóstico."
      action={
        <Badge tone={hayError ? "danger" : total === 0 ? "neutral" : tokens.length === total ? "success" : "warning"}>
          {tokens.length}/{total}
        </Badge>
      }
      className="min-h-[390px]"
    >
      <div className="token-table-wrap">
        <table className="token-table">
          <thead>
            <tr>
              <th>#</th>
              <th>Lexema</th>
              <th>Token</th>
              <th>Lín.</th>
              <th>Col.</th>
            </tr>
          </thead>
          <tbody>
            {tokens.map((token, indice) => (
              <Fragment key={`${token.lexema}-${token.linea}-${token.columna}-${indice}`}>
                <motion.tr
                  initial={{ opacity: 0, y: 8 }}
                  animate={{ opacity: 1, y: 0 }}
                  transition={{ duration: 0.18 }}
                  className={token.incorrecto ? "token-row token-row-error" : "token-row"}
                >
                  <td>{indice + 1}</td>
                  <td className="token-lexeme">{token.lexema || "EOF"}</td>
                  <td>
                    <span className={token.incorrecto ? "token-pill token-pill-error" : "token-pill"}>
                      {token.token}
                    </span>
                  </td>
                  <td>{token.linea}</td>
                  <td>{token.columna}</td>
                </motion.tr>
                {token.incorrecto ? (
                  <motion.tr
                    initial={{ opacity: 0 }}
                    animate={{ opacity: 1 }}
                    transition={{ duration: 0.16 }}
                    className="token-error-detail"
                  >
                    <td colSpan={5}>
                      <strong>{token.tipoError ?? "ERROR"}:</strong> {token.diagnostico}
                    </td>
                  </motion.tr>
                ) : null}
              </Fragment>
            ))}
            {tokens.length === 0 ? (
              <tr>
                <td className="token-empty-cell" colSpan={5}>
                  Sin tokens analizados.
                </td>
              </tr>
            ) : null}
          </tbody>
        </table>
      </div>
    </Panel>
  );
}
