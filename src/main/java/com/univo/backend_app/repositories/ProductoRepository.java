package com.univo.backend_app.repositories;

import com.univo.backend_app.models.ProductoDTO;
import com.univo.backend_app.models.EstadoProducto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductoRepository extends JpaRepository<ProductoDTO, Long> {

    List<ProductoDTO> findByEstado(EstadoProducto estado);

    // Para traer solo los productos visibles en Angular
    List<ProductoDTO> findAllByOrderByIdAsc();

}