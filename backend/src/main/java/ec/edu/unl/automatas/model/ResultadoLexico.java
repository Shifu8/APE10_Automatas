package ec.edu.unl.automatas.model;

import java.util.List;

public record ResultadoLexico(
        List<TokenAnalizado> tokens,
        List<ErrorAnalisis> erroresLexicos
) {
    public ResultadoLexico {
        tokens = List.copyOf(tokens);
        erroresLexicos = List.copyOf(erroresLexicos);
    }
}
