package com.univo.backend_app.services;

import com.univo.backend_app.models.ProductoDTO;
import com.univo.backend_app.models.EstadoProducto;
import com.univo.backend_app.repositories.ProductoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<ProductoDTO> obtenerTodos() {
        return repository.findAllByOrderByIdAsc();
    }

    public List<ProductoDTO> obtenerActivos() {
        return repository.findByEstado(EstadoProducto.ACTIVO);
    }

    public ProductoDTO guardar(ProductoDTO producto) {
        if (producto.getEstado() == null) {
            producto.setEstado(EstadoProducto.ACTIVO);
        }
        return repository.save(producto);
    }

    public Optional<ProductoDTO> obtenerPorId(Long id) {
        return repository.findById(id);
    }
    public Optional<ProductoDTO> actualizarProducto(Long id, ProductoDTO productoModificado) {
        return repository.findById(id).map(producto -> {
            productoModificado.setId(id);
            if (productoModificado.getEstado() == null) {
                productoModificado.setEstado(producto.getEstado());
            }
            return repository.save(productoModificado);
        });
    }
    
    // Borrado Lógico (no elimina en Neon, solo cambia a INACTIVO)
    public boolean desactivarProducto(Long id) {
        Optional<ProductoDTO> opt = repository.findById(id);
        if (opt.isPresent()) {
            ProductoDTO producto = opt.get();
            producto.setEstado(EstadoProducto.INACTIVO);
            repository.save(producto);
            return true;
        }
        return false;
    }
}