package com.univo.backend_app.controllers;

import com.univo.backend_app.models.EstadoProducto;
import com.univo.backend_app.models.ProductoDTO;
import com.univo.backend_app.repositories.ProductoRepository;
import com.univo.backend_app.services.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/productos")
public class InventarioController {

    private final ProductoService productoService;

    public InventarioController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // 1. GET: Retorna la lista de DTOs directo desde Neon
    @GetMapping
    public List<ProductoDTO> obtenerInventario() {
        return productoService.obtenerTodos();
    }

    // 2. POST: Recibe y guarda el DTO directamente
    @PostMapping
    public ProductoDTO registrarNuevoProducto(@RequestBody ProductoDTO nuevoProducto) {
        return productoService.guardar(nuevoProducto);
    }

    // 3. PUT: Modifica un producto existente por su ID
    @PutMapping("/{id}")
    public ResponseEntity<ProductoDTO> actualizarProducto(@PathVariable Long id, @RequestBody ProductoDTO productoModificado) {
        return productoService.actualizarProducto(id, productoModificado)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // 4. DELETE: Aplica Borrado Lógico (Cambia estado a INACTIVO)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> desactivarProducto(@PathVariable Long id) {
        boolean desactivado = productoService.desactivarProducto(id);
        if (desactivado) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}