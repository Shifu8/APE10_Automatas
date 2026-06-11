import type { AnalisisResponse } from "../types/analisis";

const API_BASE = import.meta.env.VITE_API_URL ?? "http://localhost:8080/api";

export async function analizarTexto(texto: string): Promise<AnalisisResponse> {
  const respuesta = await fetch(`${API_BASE}/analizar`, {
    method: "POST",
    headers: {
      "Content-Type": "application/json",
    },
    body: JSON.stringify({ texto }),
  });

  if (!respuesta.ok) {
    throw new Error("El backend no pudo procesar la solicitud.");
  }

  return respuesta.json() as Promise<AnalisisResponse>;
}
