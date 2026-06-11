package ec.edu.unl.automatas.dto;

import ec.edu.unl.automatas.model.ErrorAnalisis;
import ec.edu.unl.automatas.model.NodoArbol;
import ec.edu.unl.automatas.model.ProduccionAplicada;
import ec.edu.unl.automatas.model.TokenAnalizado;
import java.util.List;

public record AnalisisResponse(
        boolean valido,
        List<TokenAnalizado> tokens,
        List<ErrorAnalisis> erroresLexicos,
        List<ErrorAnalisis> erroresSintacticos,
        List<ErrorAnalisis> erroresSemanticos,
        List<ProduccionAplicada> produccionesAplicadas,
        NodoArbol arbol,
        boolean gramaticaAmbigua,
        ReporteGramaticaDto reporteGramatica
) {
}
