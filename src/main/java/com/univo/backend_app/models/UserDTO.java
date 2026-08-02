package com.univo.backend_app.models;

import jakarta.persistence.*;

@Entity
@Table(name = "users") // Apunta a tu tabla física de la BD
public class UserDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String email;
    private String password;

    // Constructor vacío obligatorio para JPA
    public UserDTO() {}

    // Constructor con parámetros
    public UserDTO(String email, String password) {
        this.email = email;
        this.password = password;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}