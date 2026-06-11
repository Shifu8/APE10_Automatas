package ec.edu.unl.automatas.service;

import ec.edu.unl.automatas.model.ErrorAnalisis;
import ec.edu.unl.automatas.model.TokenAnalizado;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class SemanticaService {

    public List<ErrorAnalisis> validar(List<TokenAnalizado> tokens) {
        List<ErrorAnalisis> errores = new ArrayList<>();
        List<Integer> pasos = new ArrayList<>();

        for (int indice = 0; indice < tokens.size(); indice++) {
            TokenAnalizado actual = tokens.get(indice);
            if (es(actual, "INGREDIENT")) {
                validarCantidadIngrediente(tokens, indice, errores);
            }
            if (es(actual, "STEP")) {
                int numeroPaso = valorEntero(tokens.get(indice + 1));
                pasos.add(numeroPaso);
                validarMinutos(tokens, indice, errores);
            }
        }

        validarSecuenciaPasos(tokens, pasos, errores);
        return errores;
    }

    private void validarCantidadIngrediente(List<TokenAnalizado> tokens, int indice, List<ErrorAnalisis> errores) {
        TokenAnalizado cantidad = tokens.get(indice + 2);
        if (valorEntero(cantidad) <= 0) {
            errores.add(new ErrorAnalisis("SEMANTICO", "La cantidad debe ser mayor que cero.", cantidad.linea(), cantidad.columna(), cantidad.lexema()));
        }
    }

    private void validarMinutos(List<TokenAnalizado> tokens, int indice, List<ErrorAnalisis> errores) {
        TokenAnalizado accion = tokens.get(indice + 3);
        if (es(accion, "BOIL")) {
            TokenAnalizado minutos = tokens.get(indice + 6);
            if (valorEntero(minutos) <= 0) {
                errores.add(new ErrorAnalisis("SEMANTICO", "Los minutos deben ser mayores que cero.", minutos.linea(), minutos.columna(), minutos.lexema()));
            }
        }
    }

    private void validarSecuenciaPasos(List<TokenAnalizado> tokens, List<Integer> pasos, List<ErrorAnalisis> errores) {
        for (int indice = 0; indice < pasos.size(); indice++) {
            int esperado = indice + 1;
            int recibido = pasos.get(indice);
            TokenAnalizado tokenPaso = buscarNumeroPaso(tokens, indice);
            if (indice == 0 && recibido != 1) {
                errores.add(new ErrorAnalisis("SEMANTICO", "La numeracion de pasos debe iniciar en 1.", tokenPaso.linea(), tokenPaso.columna(), tokenPaso.lexema()));
                continue;
            }
            if (indice > 0 && recibido != esperado) {
                errores.add(new ErrorAnalisis("SEMANTICO", "La secuencia de pasos debe ser consecutiva.", tokenPaso.linea(), tokenPaso.columna(), tokenPaso.lexema()));
            }
        }
    }

    private TokenAnalizado buscarNumeroPaso(List<TokenAnalizado> tokens, int posicionPaso) {
        int contador = -1;
        for (int indice = 0; indice < tokens.size(); indice++) {
            if (es(tokens.get(indice), "STEP")) {
                contador++;
                if (contador == posicionPaso) {
                    return tokens.get(indice + 1);
                }
            }
        }
        return tokens.get(tokens.size() - 1);
    }

    private int valorEntero(TokenAnalizado token) {
        return Integer.parseInt(token.lexema());
    }

    private boolean es(TokenAnalizado token, String esperado) {
        return token.token().equals(esperado);
    }
}
