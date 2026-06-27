package com.cl.servicios;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.cl.modelos.Usuario;
import com.cl.repositorios.RepositorioUsuarios;

@Service
public class ServicioUsuarios {

    @Autowired
    private RepositorioUsuarios repo;

    // Registra
    public Usuario registrarUsuario(Usuario nuevoUsuario) {
        String contrasenaEncriptada = BCrypt.hashpw(nuevoUsuario.getContrasena(), BCrypt.gensalt());
        nuevoUsuario.setContrasena(contrasenaEncriptada);
        return repo.save(nuevoUsuario);
    }

    // Buscar por nombre de usuario
    public Usuario buscarPorNombreUsuario(String nombreUsuario) {
        return repo.findByNombreUsuario(nombreUsuario);
    }

    // Autenticar Login
    public boolean autenticarUsuario(String nombreUsuario, String contrasenaPlana) {
        Usuario usuario = repo.findByNombreUsuario(nombreUsuario);
        if (usuario == null) {
            return false;
        }
        // Compara la clave del formulario contra el hash guardado
        return BCrypt.checkpw(contrasenaPlana, usuario.getContrasena());
    }
}