package ec.edu.unl.automatas.service;

import ec.edu.unl.automatas.dto.AnalisisResponse;
import ec.edu.unl.automatas.dto.ReporteGramaticaDto;
import ec.edu.unl.automatas.model.ErrorAnalisis;
import ec.edu.unl.automatas.model.NodoArbol;
import ec.edu.unl.automatas.model.ProduccionAplicada;
import ec.edu.unl.automatas.model.ResultadoLexico;
import ec.edu.unl.automatas.model.ResultadoParser;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AnalizadorService {

    private final LexerService lexerService;
    private final DiagnosticoSintacticoService diagnosticoSintacticoService;
    private final ParserService parserService;
    private final SemanticaService semanticaService;

    public AnalizadorService(
            LexerService lexerService,
            DiagnosticoSintacticoService diagnosticoSintacticoService,
            ParserService parserService,
            SemanticaService semanticaService
    ) {
        this.lexerService = lexerService;
        this.diagnosticoSintacticoService = diagnosticoSintacticoService;
        this.parserService = parserService;
        this.semanticaService = semanticaService;
    }

    public AnalisisResponse analizar(String texto) {
        ResultadoLexico resultadoLexico = lexerService.analizar(texto);
        if (!resultadoLexico.erroresLexicos().isEmpty()) {
            return respuesta(false, resultadoLexico, resultadoLexico.erroresLexicos(), List.of(), List.of(), null);
        }

        List<ErrorAnalisis> erroresSintacticos = diagnosticoSintacticoService.diagnosticar(resultadoLexico.tokens());
        if (!erroresSintacticos.isEmpty()) {
            return respuesta(false, resultadoLexico, List.of(), erroresSintacticos, List.of(), null);
        }

        ResultadoParser resultadoParser;
        try {
            resultadoParser = parserService.analizar(texto);
        } catch (ExcepcionSintactica excepcion) {
            return respuesta(false, resultadoLexico, List.of(), List.of(excepcion.getError()), List.of(), null);
        }

        List<ErrorAnalisis> erroresSemanticos = semanticaService.validar(resultadoLexico.tokens());
        boolean valido = erroresSemanticos.isEmpty();
        return new AnalisisResponse(
                valido,
                resultadoLexico.tokens(),
                List.of(),
                List.of(),
                erroresSemanticos,
                resultadoParser.produccionesAplicadas(),
                resultadoParser.arbol(),
                false,
                ReporteGramaticaDto.libreDeConflictos()
        );
    }

    private AnalisisResponse respuesta(
            boolean valido,
            ResultadoLexico resultadoLexico,
            List<ErrorAnalisis> erroresLexicos,
            List<ErrorAnalisis> erroresSintacticos,
            List<ErrorAnalisis> erroresSemanticos,
            NodoArbol arbol
    ) {
        List<ProduccionAplicada> producciones = List.of();
        return new AnalisisResponse(
                valido,
                resultadoLexico.tokens(),
                erroresLexicos,
                erroresSintacticos,
                erroresSemanticos,
                producciones,
                arbol,
                false,
                ReporteGramaticaDto.libreDeConflictos()
        );
    }
}
