package ec.edu.unl.automatas.dto;

public record EjemploDto(
        String titulo,
        String texto,
        boolean validoEsperado,
        String descripcion
) {
}
