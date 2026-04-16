package com.universidad.mvc.service;

import com.universidad.mvc.model.Usuario;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Servicio de autenticacion con usuarios en memoria.
 * En un entorno real, estas credenciales se consultarian contra una base de datos
 * y las contrasenas se almacenarian con hash (BCrypt / Argon2).
 */
public class UsuarioService {

    private static final UsuarioService INSTANCE = new UsuarioService();

    private final Map<String, String> credenciales = new HashMap<>();
    private final Map<String, Usuario> usuarios = new HashMap<>();

    private UsuarioService() {
        registrarUsuario("admin", "Admin123!", "admin@universidad.edu", "ADMIN");
        registrarUsuario("viewer", "View456!", "viewer@universidad.edu", "VIEWER");
    }

    public static UsuarioService getInstance() {
        return INSTANCE;
    }

    private void registrarUsuario(String username, String password, String email, String rol) {
        credenciales.put(username, password);
        usuarios.put(username, new Usuario(username, email, rol));
    }

    public Optional<Usuario> autenticar(String username, String password) {
        if (username == null || password == null) {
            return Optional.empty();
        }
        String esperada = credenciales.get(username);
        if (esperada != null && esperada.equals(password)) {
            return Optional.ofNullable(usuarios.get(username));
        }
        return Optional.empty();
    }
}
