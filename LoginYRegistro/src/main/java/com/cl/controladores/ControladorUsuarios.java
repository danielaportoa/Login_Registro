package com.cl.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.cl.modelos.Usuario;
import com.cl.servicios.ServicioUsuarios;
import jakarta.validation.Valid;

@Controller
public class ControladorUsuarios {

    @Autowired
    private ServicioUsuarios servicio;

    // Desplegue "/"
    @GetMapping("/")
    public String index(@ModelAttribute("nuevoUsuario") Usuario nuevoUsuario) {
        return "index";
    }

    // Procesar Registro
    @PostMapping("/procesa/registro")
    public String procesarRegistro(@Valid @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario, BindingResult result) {
        
        // 1. Validar contraseña
        if (!nuevoUsuario.getContrasena().equals(nuevoUsuario.getConfirmacionContrasena())) {
            result.rejectValue("confirmacionContrasena", "Matches", "La confirmación de la contraseña no coincide.");
        }
        
        // 2. Validar nombre de usuario
        if (servicio.buscarPorNombreUsuario(nuevoUsuario.getNombreUsuario()) != null) {
            result.rejectValue("nombreUsuario", "Unique", "Ese nombre de usuario ya se encuentra registrado.");
        }

        if (result.hasErrors()) {
            return "index";
        }

        servicio.registrarUsuario(nuevoUsuario);
        return "redirect:/inicio";
    }

    // Procesar Login
    @PostMapping("/procesa/login")
    public String procesarLogin(
            @RequestParam("nombreUsuarioLogin") String nombreUsuario,
            @RequestParam("contrasenaLogin") String contrasena,
            Model modelo, @ModelAttribute("nuevoUsuario") Usuario nuevoUsuario) {

        boolean exito = servicio.autenticarUsuario(nombreUsuario, contrasena);

        if (!exito) {
            // Error 
            modelo.addAttribute("errorLogin", "Credenciales incorrectas. Inténtalo de nuevo.");
            return "index";
        }

        return "redirect:/inicio";
    }

    // Ruta
    @GetMapping("/inicio")
    public String inicio() {
        return "inicio";
    }
}