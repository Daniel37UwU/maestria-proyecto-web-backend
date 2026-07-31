package com.univo.backend_app.controllers;

import com.univo.backend_app.models.UserDTO;
import com.univo.backend_app.repositories.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users") // URL base para los usuarios

public class UserController {

    private final UserRepository repository;

    // Inyección de dependencia por constructor (Tu estilo estándar)
    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<UserDTO> listaUsuarios() {
        return repository.findAll();    // Hace un SELECT * FROM users
    }

    @PostMapping
    public UserDTO guardarUsuario(@RequestBody UserDTO nuevoUsuario) {
        return repository.save(nuevoUsuario);   // Hace un INSERT INTO users
    }
}