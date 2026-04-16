package com.universidad.mvc.model;

/**
 * Modelo de dominio Usuario del sistema.
 */
public class Usuario {

    private String username;
    private String email;
    private String rol; // "ADMIN" o "VIEWER"

    public Usuario() {
    }

    public Usuario(String username, String email, String rol) {
        this.username = username;
        this.email = email;
        this.rol = rol;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean esAdmin() {
        return "ADMIN".equals(rol);
    }
}
