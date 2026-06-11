package ec.edu.unl.automatas.config;

import ec.edu.unl.automatas.model.ErrorAnalisis;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> manejarExcepcion(Exception excepcion) {
        ErrorAnalisis error = new ErrorAnalisis(
                "SISTEMA",
                excepcion.getMessage(),
                0,
                0,
                ""
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("valido", false, "errores", List.of(error)));
    }
}
