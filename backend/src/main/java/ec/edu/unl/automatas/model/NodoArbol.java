package ec.edu.unl.automatas.model;

import java.util.List;

public record NodoArbol(String nombre, List<NodoArbol> hijos) {

    public NodoArbol(String nombre) {
        this(nombre, List.of());
    }

    public NodoArbol {
        hijos = hijos == null ? List.of() : List.copyOf(hijos);
    }
}
