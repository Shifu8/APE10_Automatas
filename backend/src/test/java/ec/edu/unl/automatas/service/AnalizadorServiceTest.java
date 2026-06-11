package ec.edu.unl.automatas.service;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import ec.edu.unl.automatas.dto.AnalisisResponse;
import ec.edu.unl.automatas.dto.EjemploDto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class AnalizadorServiceTest {

    @Autowired
    private AnalizadorService analizadorService;

    @Autowired
    private EjemploService ejemploService;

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
}
