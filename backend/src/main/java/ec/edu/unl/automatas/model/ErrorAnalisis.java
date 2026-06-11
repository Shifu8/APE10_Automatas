package ec.edu.unl.automatas.model;

public record ErrorAnalisis(
        String tipo,
        String mensaje,
        int linea,
        int columna,
        String lexema
) {
}
