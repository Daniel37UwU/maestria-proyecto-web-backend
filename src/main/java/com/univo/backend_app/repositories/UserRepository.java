package com.univo.backend_app.repositories;

import com.univo.backend_app.models.UserDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<UserDTO, Long> {

    // Esta función permite buscar en la tabla filtrando por la columna 'email'
    Optional<UserDTO> findByEmail(String email);
}