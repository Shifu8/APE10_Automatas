package ec.edu.unl.automatas.model;

public record TokenAnalizado(
        String lexema,
        String token,
        int linea,
        int columna
) {
}
