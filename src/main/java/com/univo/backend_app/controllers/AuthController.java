package com.univo.backend_app.controllers;

import com.univo.backend_app.models.UserDTO;
import com.univo.backend_app.repositories.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.security.Key;
import java.util.Date;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    // Llave secreta para firmar el token
    private final Key secretKey = Keys.secretKeyFor(SignatureAlgorithm.HS256);

    // Conexión automática con el Repositorio de la Base de Datos
    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credenciales) {
        String emailRecibido = credenciales.get("email");
        String passwordRecibido = credenciales.get("password");

        // CONSULTA REAL A LA BASE DE DATOS
        // Buscamos al usuario por su email
        Optional<UserDTO> userOpt = userRepository.findByEmail(emailRecibido);

        // Validamos si el usuario existe y si su contraseña en base de datos coincide con la ingresada
        if (userOpt.isPresent() && userOpt.get().getPassword().equals(passwordRecibido)) {

            UserDTO usuarioReal = userOpt.get();

            // Si son correctas, construimos el Pasaporte (JWT)
            String token = Jwts.builder()
                    .setSubject(emailRecibido) // A quién le pertenece
                    .claim("rol", "ADMIN") // Qué permisos tiene
                    .setIssuedAt(new Date()) // Fecha de creación
                    .setExpiration(new Date(System.currentTimeMillis() + 86400000)) // Caduca en 1 día
                    .signWith(secretKey) // Lo firmamos
                    .compact();

            // Devolvemos el token con un código HTTP 200 (OK)
            return ResponseEntity.ok(Map.of("token", token));
        } else {
            // Si fallan, devolvemos un error 401 (No Autorizado)
            return ResponseEntity.status(401).body(Map.of("error", "Credenciales incorrectas"));
        }
    }
}