package ec.edu.unl.automatas.service;

import ec.edu.unl.automatas.model.ErrorAnalisis;
import ec.edu.unl.automatas.model.TokenAnalizado;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class DiagnosticoSintacticoService {

    public List<ErrorAnalisis> diagnosticar(List<TokenAnalizado> tokens) {
        List<ErrorAnalisis> errores = new ArrayList<>();
        if (tokens.isEmpty()) {
            errores.add(new ErrorAnalisis("SINTACTICO", "La entrada no contiene tokens para analizar.", 1, 1, ""));
            return errores;
        }

        int indice = 0;
        boolean tieneIngredientes = false;
        boolean tienePasos = false;
        boolean seccionPasos = false;

        while (indice < tokens.size() && errores.isEmpty()) {
            TokenAnalizado actual = tokens.get(indice);
            if (!seccionPasos && es(actual, "INGREDIENT")) {
                tieneIngredientes = true;
                indice = validarIngrediente(tokens, indice, errores);
                continue;
            }

            if (es(actual, "STEP")) {
                if (!tieneIngredientes) {
                    errores.add(error(actual, "Debe declararse al menos un ingrediente antes de los pasos."));
                    break;
                }
                seccionPasos = true;
                tienePasos = true;
                indice = validarPaso(tokens, indice, errores);
                continue;
            }

            if (seccionPasos && es(actual, "INGREDIENT")) {
                errores.add(error(actual, "Orden incorrecto de tokens. Los ingredientes deben declararse antes de los pasos."));
                break;
            }

            String esperado = seccionPasos ? "STEP" : "INGREDIENT o STEP";
            errores.add(error(actual, "Orden incorrecto de tokens. Se esperaba " + esperado + "."));
        }

        if (errores.isEmpty() && !tieneIngredientes) {
            errores.add(new ErrorAnalisis("SINTACTICO", "La receta debe incluir al menos un ingrediente.", 1, 1, ""));
        }
        if (errores.isEmpty() && !tienePasos) {
            TokenAnalizado referencia = tokens.get(tokens.size() - 1);
            errores.add(error(referencia, "La receta debe incluir al menos un paso."));
        }
        return errores;
    }

    private int validarIngrediente(List<TokenAnalizado> tokens, int indice, List<ErrorAnalisis> errores) {
        TokenAnalizado ingrediente = tokens.get(indice);
        indice++;
        indice = esperar(tokens, indice, ":", "Se esperaba ':' despues de INGREDIENT.", errores);
        indice = esperar(tokens, indice, "NUMERO", "Se esperaba una cantidad numerica despues de ':'.", errores);
        if (indice >= 0) {
            if (indice >= tokens.size() || (!es(tokens.get(indice), "GRAMS") && !es(tokens.get(indice), "ML"))) {
                errores.add(errorEn(tokens, indice, "Se esperaba GRAMS o ML despues de la cantidad."));
                return -1;
            }
            indice++;
        }
        indice = esperar(tokens, indice, "OF", "Se esperaba OF despues de la unidad.", errores);
        indice = esperar(tokens, indice, "IDENTIFICADOR", "Se esperaba el nombre del ingrediente despues de OF.", errores);
        indice = esperar(tokens, indice, ";", "Falta ';' al finalizar la declaracion de ingrediente.", errores);
        return indice < 0 ? tokens.size() : indice;
    }

    private int validarPaso(List<TokenAnalizado> tokens, int indice, List<ErrorAnalisis> errores) {
        indice++;
        indice = esperar(tokens, indice, "NUMERO", "Se esperaba el numero del paso despues de STEP.", errores);
        indice = esperar(tokens, indice, ":", "Se esperaba ':' despues del numero de paso.", errores);
        if (indice < 0) {
            return tokens.size();
        }
        if (indice >= tokens.size()) {
            errores.add(errorEn(tokens, indice, "Produccion incompleta. Se esperaba BOIL o ADD."));
            return tokens.size();
        }

        TokenAnalizado accion = tokens.get(indice);
        if (es(accion, "ADD")) {
            indice++;
            indice = esperar(tokens, indice, "IDENTIFICADOR", "Se esperaba un identificador despues de ADD.", errores);
        } else if (es(accion, "BOIL")) {
            indice++;
            indice = esperar(tokens, indice, "IDENTIFICADOR", "Se esperaba un identificador despues de BOIL.", errores);
            indice = esperar(tokens, indice, "FOR", "Se esperaba FOR despues del identificador.", errores);
            indice = esperar(tokens, indice, "NUMERO", "Se esperaba la cantidad de minutos despues de FOR.", errores);
            indice = esperar(tokens, indice, "MINUTES", "Se esperaba MINUTES despues del numero.", errores);
        } else {
            errores.add(error(accion, "Palabra reservada mal utilizada. Se esperaba BOIL o ADD en la accion del paso."));
            return tokens.size();
        }

        indice = esperar(tokens, indice, ";", "Falta ';' al finalizar el paso.", errores);
        return indice < 0 ? tokens.size() : indice;
    }

    private int esperar(List<TokenAnalizado> tokens, int indice, String tokenEsperado, String mensaje, List<ErrorAnalisis> errores) {
        if (indice < 0) {
            return -1;
        }
        if (indice >= tokens.size() || !es(tokens.get(indice), tokenEsperado)) {
            errores.add(errorEn(tokens, indice, mensaje));
            return -1;
        }
        return indice + 1;
    }

    private ErrorAnalisis errorEn(List<TokenAnalizado> tokens, int indice, String mensaje) {
        if (indice >= 0 && indice < tokens.size()) {
            return error(tokens.get(indice), mensaje);
        }
        TokenAnalizado ultimo = tokens.isEmpty() ? new TokenAnalizado("", "EOF", 1, 1) : tokens.get(tokens.size() - 1);
        return new ErrorAnalisis("SINTACTICO", mensaje, ultimo.linea(), ultimo.columna() + ultimo.lexema().length(), "EOF");
    }

    private ErrorAnalisis error(TokenAnalizado token, String mensaje) {
        return new ErrorAnalisis("SINTACTICO", mensaje, token.linea(), token.columna(), token.lexema());
    }

    private boolean es(TokenAnalizado token, String esperado) {
        return token.token().equals(esperado);
    }
}
