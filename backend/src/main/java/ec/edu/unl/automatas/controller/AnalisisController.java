package ec.edu.unl.automatas.controller;

import ec.edu.unl.automatas.dto.AnalisisResponse;
import ec.edu.unl.automatas.dto.AnalizarRequest;
import ec.edu.unl.automatas.dto.EjemploDto;
import ec.edu.unl.automatas.service.AnalizadorService;
import ec.edu.unl.automatas.service.EjemploService;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AnalisisController {

    private final AnalizadorService analizadorService;
    private final EjemploService ejemploService;

    public AnalisisController(AnalizadorService analizadorService, EjemploService ejemploService) {
        this.analizadorService = analizadorService;
        this.ejemploService = ejemploService;
    }

    @PostMapping("/analizar")
    public AnalisisResponse analizar(@RequestBody AnalizarRequest request) {
        return analizadorService.analizar(request.texto());
    }

    @GetMapping("/ejemplos")
    public Map<String, List<EjemploDto>> ejemplos() {
        return ejemploService.obtenerEjemplos();
    }
}
