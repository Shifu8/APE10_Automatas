package ec.edu.unl.automatas.dto;

public record ReporteGramaticaDto(
        String estado,
        int conflictosShiftReduce,
        int conflictosReduceReduce,
        String explicacion
) {
    public static ReporteGramaticaDto libreDeConflictos() {
        return new ReporteGramaticaDto(
                "Gramática libre de conflictos",
                0,
                0,
                "La gramática fue generada con CUP esperando cero conflictos shift/reduce y cero conflictos reduce/reduce."
        );
    }
}
