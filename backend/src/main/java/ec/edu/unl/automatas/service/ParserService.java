package ec.edu.unl.automatas.service;

import ec.edu.unl.automatas.lexer.Lexer;
import ec.edu.unl.automatas.model.NodoArbol;
import ec.edu.unl.automatas.model.ResultadoParser;
import ec.edu.unl.automatas.parser.Parser;
import ec.edu.unl.automatas.parser.PlainSymbolFactory;
import java.io.StringReader;
import java_cup.runtime.Symbol;
import org.springframework.stereotype.Service;

@Service
public class ParserService {

    public ResultadoParser analizar(String texto) {
        try {
            Lexer lexer = new Lexer(new StringReader(texto == null ? "" : texto));
            Parser parser = new Parser(lexer, new PlainSymbolFactory());
            Symbol simbolo = parser.parse();
            return new ResultadoParser((NodoArbol) simbolo.value, parser.getProduccionesAplicadas());
        } catch (ExcepcionSintactica excepcion) {
            throw excepcion;
        } catch (Exception excepcion) {
            throw new IllegalStateException("No fue posible ejecutar el analizador sintactico.", excepcion);
        }
    }
}
