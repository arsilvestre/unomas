package com.unomas.service;
import com.unomas.model.dominio.Usuario;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Servicio para la gestión de usuarios.
 */
@Service
public class UsuarioService {

    private final List<Usuario> usuarios = new ArrayList<>();

    /**
     * Registra un nuevo usuario.
     * @param usuario El usuario a registrar.
     * @return El usuario registrado.
     */
    public Usuario registrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
        return usuario;
    }

    /**
     * Busca un usuario por su ID.
     * @param id El ID del usuario a buscar.
     * @return El usuario encontrado o null si no existe.
     */
    public Usuario buscarUsuario(int id) {
        return usuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    /**
     * Obtiene todos los usuarios.
     * @return Una lista de todos los usuarios.
     */
    public List<Usuario> obtenerTodosLosUsuarios() {
        return usuarios;
    }
}
