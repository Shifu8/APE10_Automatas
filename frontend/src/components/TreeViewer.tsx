import { motion } from "framer-motion";
import { ArrowLeft, Maximize2 } from "lucide-react";
import { useState } from "react";
import type { NodoArbol } from "../types/analisis";
import { Panel } from "./Panel";
import { Badge } from "./ui/badge";
import { Button } from "./ui/button";

interface TreeViewerProps {
  arbol: NodoArbol | null;
}

interface DisplayNode {
  name: string;
  value?: string;
  children?: DisplayNode[];
}

const NO_TERMINALES = new Set([
  "Receta",
  "ListaIngredientes",
  "Ingrediente",
  "ListaPasos",
  "Paso",
  "Accion",
]);

const ACCIONES = new Set(["BOIL", "ADD"]);
const UNIDADES = new Set(["GRAMS", "ML", "MINUTES"]);
const SIMBOLOS = new Set([":", ";"]);

export function TreeViewer({ arbol }: TreeViewerProps) {
  const displayTree = arbol ? transformNode(arbol) : null;
  const [openFullView, setOpenFullView] = useState(false);

  return (
    <>
      <Panel
        title="Árbol sintáctico generado"
        subtitle="Vista por niveles inspirada en APE8: no terminales, terminales y lexemas."
        action={
          <div className="tree-actions">
            <Badge tone={displayTree ? "success" : "neutral"}>{displayTree ? "Activo" : "Vacío"}</Badge>
            {displayTree ? (
              <Button type="button" size="sm" variant="secondary" onClick={() => setOpenFullView(true)}>
                <Maximize2 className="h-4 w-4" />
                Vista completa
              </Button>
            ) : null}
          </div>
        }
        className="tree-panel min-h-[390px]"
      >
        {!displayTree ? <div className="tree-empty">Sin árbol generado.</div> : <TreeCanvas tree={displayTree} compact />}
      </Panel>

      {openFullView && displayTree ? (
        <div className="tree-modal-backdrop" role="dialog" aria-modal="true" aria-label="Vista completa del árbol">
          <motion.div
            className="tree-modal"
            initial={{ opacity: 0, scale: 0.96, y: 18 }}
            animate={{ opacity: 1, scale: 1, y: 0 }}
            transition={{ duration: 0.22 }}
          >
            <div className="tree-modal-header">
              <div>
                <p>Vista completa</p>
                <h2>Árbol de derivación generado por CUP</h2>
              </div>
              <Button type="button" variant="secondary" onClick={() => setOpenFullView(false)}>
                <ArrowLeft className="h-4 w-4" />
                Volver
              </Button>
            </div>
            <TreeCanvas tree={displayTree} />
          </motion.div>
        </div>
      ) : null}
    </>
  );
}

function TreeCanvas({ tree, compact = false }: { tree: DisplayNode; compact?: boolean }) {
  return (
    <div className={compact ? "tree-scroll tree-scroll-compact" : "tree-scroll tree-scroll-full"}>
      <div className="tree-guide" aria-label="Guía de lectura del árbol">
        <span>
          <strong>Receta</strong> raíz
        </span>
        <span>
          <strong>ListaIngredientes</strong> rama izquierda
        </span>
        <span>
          <strong>ListaPasos</strong> rama derecha
        </span>
      </div>

      <div className="tree-legend" aria-label="Leyenda del árbol">
        <span className="legend-item legend-non-terminal">No terminal</span>
        <span className="legend-item legend-terminal">Terminal</span>
        <span className="legend-item legend-lexeme">Lexema</span>
      </div>

      <div className="tree-canvas">
        <ul className="tree-root">
          <TreeNode node={tree} />
        </ul>
      </div>
    </div>
  );
}

function TreeNode({ node }: { node: DisplayNode }) {
  const hasChildren = Boolean(node.children?.length);
  const nodeClass = getNodeClass(node, hasChildren);

  return (
    <motion.li
      className={`tree-item ${hasChildren ? "has-children" : ""}`}
      initial={{ opacity: 0, y: 8, scale: 0.98 }}
      animate={{ opacity: 1, y: 0, scale: 1 }}
      transition={{ duration: 0.24 }}
    >
      <div className={`tree-node ${nodeClass}`}>
        <span className="node-label">{node.name}</span>
        {node.value ? <code className="node-lexeme">{node.value}</code> : null}
      </div>

      {hasChildren ? (
        <ul className="tree-children">
          {node.children?.map((child, index) => (
            <TreeNode key={`${child.name}-${child.value ?? "node"}-${index}`} node={child} />
          ))}
        </ul>
      ) : null}
    </motion.li>
  );
}

function transformNode(node: NodoArbol): DisplayNode {
  const terminal = parseTerminal(node.nombre);
  if (terminal) {
    return terminal;
  }

  return {
    name: node.nombre,
    children: node.hijos?.map(transformNode) ?? [],
  };
}

function parseTerminal(nombre: string): DisplayNode | null {
  const match = nombre.match(/^(.+)\((.*)\)$/);
  if (!match) {
    return null;
  }

  return {
    name: normalizeTerminalName(match[1]),
    value: match[2],
  };
}

function normalizeTerminalName(name: string) {
  if (name === "IDENTIFICADOR") {
    return "ID";
  }
  if (name === "NUMERO") {
    return "NUM";
  }
  return name;
}

function getNodeClass(node: DisplayNode, hasChildren: boolean) {
  if (NO_TERMINALES.has(node.name) || hasChildren) {
    return "non-terminal";
  }

  if (node.name === "ID" || node.name === "NUM") {
    return "terminal variable";
  }

  if (ACCIONES.has(node.name)) {
    return "terminal operator";
  }

  if (UNIDADES.has(node.name)) {
    return "terminal unit";
  }

  if (SIMBOLOS.has(node.name)) {
    return "terminal symbol";
  }

  return "terminal";
}
