package ec.edu.unl.automatas.model;

import java.util.List;

public record ResultadoParser(
        NodoArbol arbol,
        List<ProduccionAplicada> produccionesAplicadas
) {
    public ResultadoParser {
        produccionesAplicadas = List.copyOf(produccionesAplicadas);
    }
}
