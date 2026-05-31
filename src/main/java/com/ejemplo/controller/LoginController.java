package com.ejemplo.controller;

import com.ejemplo.model.Usuario;
import com.ejemplo.service.UsuarioService;

public class LoginController {
    private UsuarioService usuarioService;

    public LoginController() {
        this.usuarioService = new UsuarioService();
    }

    
    public Usuario autenticar(String email, String contrasena) {
        return usuarioService.autenticar(email, contrasena);
    }

   
    public boolean registrarUsuario(String email, String contrasena, String rol) {
        return usuarioService.registrarUsuario(email, contrasena, rol);
    }

    
    public Usuario obtenerDatosUsuario(int idUsuario) {
        return usuarioService.obtenerPorId(idUsuario);
    }
}
