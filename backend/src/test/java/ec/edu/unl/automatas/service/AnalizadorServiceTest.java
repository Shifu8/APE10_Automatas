package ec.edu.unl.automatas.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ec.edu.unl.automatas.dto.AnalisisResponse;
import ec.edu.unl.automatas.dto.EjemploDto;
import ec.edu.unl.automatas.model.ResultadoLexico;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AnalizadorServiceTest {

    @Autowired
    private AnalizadorService analizadorService;

    @Autowired
    private EjemploService ejemploService;

    @Autowired
    private LexerService lexerService;

    @Test
    void aceptaDiezCasosValidos() {
        for (EjemploDto ejemplo : ejemploService.validos()) {
            AnalisisResponse respuesta = analizadorService.analizar(ejemplo.texto());
            assertTrue(respuesta.valido(), ejemplo.titulo());
            assertFalse(respuesta.tokens().isEmpty(), ejemplo.titulo());
            assertFalse(respuesta.produccionesAplicadas().isEmpty(), ejemplo.titulo());
            assertTrue(respuesta.erroresLexicos().isEmpty(), ejemplo.titulo());
            assertTrue(respuesta.erroresSintacticos().isEmpty(), ejemplo.titulo());
            assertTrue(respuesta.erroresSemanticos().isEmpty(), ejemplo.titulo());
        }
    }

    @Test
    void rechazaDiezCasosInvalidos() {
        for (EjemploDto ejemplo : ejemploService.invalidos()) {
            AnalisisResponse respuesta = analizadorService.analizar(ejemplo.texto());
            assertFalse(respuesta.valido(), ejemplo.titulo());
            boolean contieneErrores = !respuesta.erroresLexicos().isEmpty()
                    || !respuesta.erroresSintacticos().isEmpty()
                    || !respuesta.erroresSemanticos().isEmpty();
            assertTrue(contieneErrores, ejemplo.titulo());
        }
    }

    @Test
    void reconoceIdentificadoresConTildes() {
        ResultadoLexico resultado = lexerService.analizar("INGREDIENT: 1 GRAMS OF az\u00facar;");

        assertTrue(resultado.erroresLexicos().isEmpty());
        assertEquals(
                "az\u00facar",
                resultado.tokens().get(resultado.tokens().size() - 2).lexema()
        );
    }
}
