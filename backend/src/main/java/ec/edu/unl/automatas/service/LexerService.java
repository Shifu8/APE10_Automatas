package ec.edu.unl.automatas.service;

import ec.edu.unl.automatas.lexer.Lexer;
import ec.edu.unl.automatas.model.ResultadoLexico;
import ec.edu.unl.automatas.parser.sym;
import java.io.StringReader;
import java_cup.runtime.Symbol;
import org.springframework.stereotype.Service;

@Service
public class LexerService {

    public ResultadoLexico analizar(String texto) {
        try {
            Lexer lexer = new Lexer(new StringReader(texto == null ? "" : texto));
            Symbol simbolo;
            do {
                simbolo = lexer.next_token();
            } while (simbolo.sym != sym.EOF && lexer.getErroresLexicos().isEmpty());
            return new ResultadoLexico(lexer.getTokens(), lexer.getErroresLexicos());
        } catch (Exception excepcion) {
            throw new IllegalStateException("No fue posible ejecutar el analizador lexico.", excepcion);
        }
    }
}
