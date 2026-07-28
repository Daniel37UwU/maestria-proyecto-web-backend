package com.univo.backend_app.controllers;

import com.univo.backend_app.services.InteligenciaArtificialService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping ("/api/v1/ia")
@CrossOrigin(origins = "http://localhost:4200")
public class AiController {

    private final InteligenciaArtificialService iaService;

    // Inyección de dependencias
    public AiController(InteligenciaArtificialService iaService) {
        this.iaService = iaService;
    }

    @PostMapping ("/consulta")
    public Map<String, String> preguntarIa(@RequestBody Map<String, String> payload) {
        // Extraemos el texto del JSON usando la clave "pregunta"
        String pregunta = payload.get("pregunta");

        String respuesta = iaService.generarRespuestaSimple(pregunta);

        return Map.of("respuesta", respuesta);
    }

    // Inventario describir
    @PostMapping ("/clasificar-producto")
    public Map<String, String> clasificarProducto(@RequestBody Map<String, String> payload) {
        // Extraemos el texto del JSON usando la clave "descripcion"
        String descripcion = payload.get("descripcion");

        String respuesta = iaService.analizarDatosSaaS(descripcion);
        return Map.of("analisis", respuesta);
    }
}

