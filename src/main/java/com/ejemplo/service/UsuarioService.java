package com.ejemplo.service;

import com.ejemplo.dao.UsuarioDAO;
import com.ejemplo.model.Usuario;

public class UsuarioService {
    private UsuarioDAO usuarioDAO;

    public UsuarioService() {
        this.usuarioDAO = new UsuarioDAO();
    }


    public Usuario autenticar(String email, String contrasena) {
        
        if (email == null || email.trim().isEmpty() || contrasena == null || contrasena.trim().isEmpty()) {
            System.out.println("Email o contraseña vacíos");
            return null;
        }

        
        if (!email.contains("@")) {
            System.out.println("Email inválido");
            return null;
        }

       
        Usuario usuario = usuarioDAO.validarCredenciales(email, contrasena);
        if (usuario != null) {
            System.out.println("Autenticación exitosa para: " + email);
        } else {
            System.out.println("Fallo de autenticación para: " + email);
        }
        return usuario;
    }

   
   
    public boolean registrarUsuario(String email, String contrasena, String rol) {
        // Validaciones
        if (email == null || email.trim().isEmpty() || contrasena == null || contrasena.trim().isEmpty()) {
            System.out.println("Email o contraseña vacíos");
            return false;
        }

        if (!email.contains("@")) {
            System.out.println("Email inválido");
            return false;
        }

        if (contrasena.length() < 6) {
            System.out.println("La contraseña debe tener al menos 6 caracteres");
            return false;
        }

        if (usuarioDAO.emailExiste(email)) {
            System.out.println("El email ya está registrado");
            return false;
        }

        Usuario nuevoUsuario = new Usuario(email, contrasena, rol);
        nuevoUsuario.setRol(rol != null ? rol : "usuario");
        boolean resultado = usuarioDAO.crearUsuario(nuevoUsuario);
        if (resultado) {
            System.out.println("Usuario registrado correctamente: " + email + " (Rol: " + rol + ")");
        }
        return resultado;
    }

    
    public Usuario obtenerPorId(int id) {
        return usuarioDAO.obtenerPorId(id);
    }

    
    public boolean emailExiste(String email) {
        return usuarioDAO.emailExiste(email);
    }

       public boolean cambiarContrasena(int idUsuario, String contrasenaActual, String nuevaContrasena) {
        Usuario usuario = usuarioDAO.obtenerPorId(idUsuario);
        
        if (usuario == null) {
            System.out.println("Usuario no encontrado");
            return false;
        }

        
        Usuario usuarioValidado = usuarioDAO.validarCredenciales(usuario.getEmail(), contrasenaActual);
        if (usuarioValidado == null) {
            System.out.println("Contraseña actual incorrecta");
            return false;
        }

        if (nuevaContrasena == null || nuevaContrasena.length() < 6) {
            System.out.println("La nueva contraseña debe tener al menos 6 caracteres");
            return false;
        }

        return usuarioDAO.actualizarContrasena(idUsuario, nuevaContrasena);
    }
}
