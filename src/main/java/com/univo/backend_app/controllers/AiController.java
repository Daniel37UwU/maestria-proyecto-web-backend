package com.univo.backend_app.controllers;

import com.univo.backend_app.models.ProductoDTO;
import com.univo.backend_app.repositories.ProductoRepository;
import com.univo.backend_app.services.InteligenciaArtificialService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping ("/api/v1/ia")
public class AiController {

    private final InteligenciaArtificialService iaService;
    private final ProductoRepository productoRepository;

    // Inyección de dependencias
    public AiController(InteligenciaArtificialService iaService, ProductoRepository productoRepository) {
        this.iaService = iaService;
        this.productoRepository = productoRepository;
    }

    @PostMapping ("/consulta")
    public Map<String, String> preguntarIa(@RequestBody Map<String, String> payload) {
        // Extraemos el texto del JSON usando la clave "pregunta"
        String pregunta = payload.get("pregunta");

        String respuesta = iaService.generarRespuestaSimple(pregunta);

        return Map.of("respuesta", respuesta);
    }

    // Genera el análisis predictivo cruzando MySQL con Spring AI
    @GetMapping("/consulta/reporte-operativo")
    public ResponseEntity<?> obtenerReporteOperativo() {
        // 1. Obtener los productos reales desde tu repositorio
        List<ProductoDTO> productosEntidad = productoRepository.findAll();

        // 2. Convertirlos a la lista de ProductoDTO que espera tu servicio
        List<ProductoDTO> productosDTO = productosEntidad.stream().map(p -> {
            ProductoDTO dto = new ProductoDTO();
            dto.setNombre(p.getNombre());
            dto.setCategoria(p.getCategoria());
            dto.setStockActual(p.getStockActual());
            dto.setStockMinimo(p.getStockMinimo());
            dto.setPrecioVenta(p.getPrecioVenta());
            dto.setCostoAdquisicion(p.getCostoAdquisicion());
            dto.setUnidadesVendidas(p.getUnidadesVendidas());
            return dto;
        }).collect(Collectors.toList());

        // 3. Pasar la lista al método actualizado del servicio
        String reporteFinal = iaService.generarReportePredictivo(productosDTO);

        // 4. Retornar la respuesta en formato JSON para Angular
        return ResponseEntity.ok(Map.of("reporte", reporteFinal));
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

