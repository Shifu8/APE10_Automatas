package ec.edu.unl.automatas.service;

import ec.edu.unl.automatas.dto.EjemploDto;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class EjemploService {

    public Map<String, List<EjemploDto>> obtenerEjemplos() {
        return Map.of(
                "validos", validos(),
                "invalidos", invalidos()
        );
    }

    public List<EjemploDto> validos() {
        return List.of(
                ejemplo("Receta basica",
                        """
                        INGREDIENT: 200 GRAMS OF Flour;
                        INGREDIENT: 100 ML OF Water;
                        STEP 1: ADD Flour;
                        STEP 2: BOIL Water FOR 5 MINUTES;
                        """,
                        true, "Dos ingredientes y dos pasos consecutivos."),
                ejemplo("Solo gramos",
                        """
                        INGREDIENT: 50 GRAMS OF Salt;
                        STEP 1: ADD Salt;
                        """,
                        true, "Ingrediente medido en gramos."),
                ejemplo("Solo mililitros",
                        """
                        INGREDIENT: 250 ML OF Milk;
                        STEP 1: BOIL Milk FOR 3 MINUTES;
                        """,
                        true, "Ingrediente liquido con accion BOIL."),
                ejemplo("Tres ingredientes",
                        """
                        INGREDIENT: 300 GRAMS OF Rice;
                        INGREDIENT: 500 ML OF Water;
                        INGREDIENT: 10 GRAMS OF Salt;
                        STEP 1: ADD Rice;
                        STEP 2: ADD Salt;
                        STEP 3: BOIL Water FOR 12 MINUTES;
                        """,
                        true, "Lista de ingredientes y pasos extendida."),
                ejemplo("Identificadores compuestos",
                        """
                        INGREDIENT: 2 GRAMS OF SeaSalt;
                        INGREDIENT: 30 ML OF OliveOil;
                        STEP 1: ADD SeaSalt;
                        STEP 2: ADD OliveOil;
                        """,
                        true, "Identificadores alfabeticos compuestos."),
                ejemplo("Secuencia larga",
                        """
                        INGREDIENT: 100 GRAMS OF Pasta;
                        INGREDIENT: 700 ML OF Water;
                        STEP 1: BOIL Water FOR 8 MINUTES;
                        STEP 2: ADD Pasta;
                        STEP 3: BOIL Pasta FOR 10 MINUTES;
                        """,
                        true, "Pasos consecutivos hasta el tres."),
                ejemplo("Minutos grandes",
                        """
                        INGREDIENT: 1 ML OF Extract;
                        STEP 1: BOIL Extract FOR 120 MINUTES;
                        """,
                        true, "Valores numericos mayores a un digito."),
                ejemplo("Varias acciones ADD",
                        """
                        INGREDIENT: 20 GRAMS OF Sugar;
                        INGREDIENT: 15 GRAMS OF Cocoa;
                        STEP 1: ADD Sugar;
                        STEP 2: ADD Cocoa;
                        """,
                        true, "Acciones ADD consecutivas."),
                ejemplo("Mezcla de unidades",
                        """
                        INGREDIENT: 80 GRAMS OF Coffee;
                        INGREDIENT: 200 ML OF Water;
                        STEP 1: ADD Coffee;
                        STEP 2: BOIL Water FOR 4 MINUTES;
                        """,
                        true, "Uso de GRAMS y ML."),
                ejemplo("Receta minima",
                        """
                        INGREDIENT: 1 GRAMS OF Yeast;
                        STEP 1: ADD Yeast;
                        """,
                        true, "Derivacion minima valida.")
        );
    }

    public List<EjemploDto> invalidos() {
        return List.of(
                ejemplo("Caracter invalido",
                        """
                        INGREDIENT: 200 GRAMS OF Flour;
                        @
                        STEP 1: ADD Flour;
                        """,
                        false, "Debe producir error lexico."),
                ejemplo("Falta dos puntos",
                        """
                        INGREDIENT 200 GRAMS OF Flour;
                        STEP 1: ADD Flour;
                        """,
                        false, "Debe indicar que falta ':' despues de INGREDIENT."),
                ejemplo("Cantidad cero",
                        """
                        INGREDIENT: 0 GRAMS OF Flour;
                        STEP 1: ADD Flour;
                        """,
                        false, "Debe producir error semantico de cantidad."),
                ejemplo("Paso inicia en cero",
                        """
                        INGREDIENT: 100 GRAMS OF Flour;
                        STEP 0: ADD Flour;
                        """,
                        false, "Debe validar numeracion inicial."),
                ejemplo("Minutos cero",
                        """
                        INGREDIENT: 300 ML OF Water;
                        STEP 1: BOIL Water FOR 0 MINUTES;
                        """,
                        false, "Debe validar minutos positivos."),
                ejemplo("Secuencia no consecutiva",
                        """
                        INGREDIENT: 100 GRAMS OF Flour;
                        INGREDIENT: 50 ML OF Water;
                        STEP 1: ADD Flour;
                        STEP 2: ADD Water;
                        STEP 5: ADD Flour;
                        """,
                        false, "Debe detectar salto en la numeracion."),
                ejemplo("Falta punto y coma",
                        """
                        INGREDIENT: 200 GRAMS OF Flour
                        STEP 1: ADD Flour;
                        """,
                        false, "Debe indicar que falta ';'."),
                ejemplo("Accion incompleta",
                        """
                        INGREDIENT: 200 GRAMS OF Flour;
                        STEP 1: BOIL Flour FOR MINUTES;
                        """,
                        false, "Debe indicar produccion incompleta."),
                ejemplo("Reservada mal usada",
                        """
                        INGREDIENT: 200 GRAMS OF Flour;
                        STEP 1: GRAMS Flour;
                        """,
                        false, "Debe rechazar palabra reservada en la accion."),
                ejemplo("Ingrediente despues de pasos",
                        """
                        INGREDIENT: 200 GRAMS OF Flour;
                        STEP 1: ADD Flour;
                        INGREDIENT: 100 ML OF Water;
                        """,
                        false, "Debe detectar orden incorrecto de declaraciones.")
        );
    }

    private EjemploDto ejemplo(String titulo, String texto, boolean validoEsperado, String descripcion) {
        return new EjemploDto(titulo, texto.strip(), validoEsperado, descripcion);
    }
}
