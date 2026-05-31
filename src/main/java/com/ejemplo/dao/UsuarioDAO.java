package com.ejemplo.dao;

import com.ejemplo.model.Usuario;
import com.ejemplo.util.ConexionBD;
import at.favre.lib.crypto.bcrypt.BCrypt;

import java.sql.*;

public class UsuarioDAO {
    private Connection conexion;

    public UsuarioDAO() {
        this.conexion = ConexionBD.obtenerConexion();
    }

    
    private String encriptarContrasena(String contrasena) {
        return BCrypt.withDefaults().hashToString(12, contrasena.toCharArray());
    }

    
    private boolean verificarContrasena(String contrasena, String hash) {
        return BCrypt.verifyer().verify(contrasena.toCharArray(), hash).verified;
    }

    
    public Usuario obtenerPorEmail(String email) {
        String sql = "SELECT email, contrasena, rol FROM usuarios WHERE email = ?";
        try (PreparedStatement pst = conexion.prepareStatement(sql)) {
            pst.setString(1, email);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                int id = 0;
                String rol = rs.getString("rol");
                boolean activo = true; 
                Timestamp fechaCreacion = null;
                
               
                if (rol == null || rol.trim().isEmpty()) {
                rol = "usuario"; 
}
                
                try {
                    rol = rs.getString("rol");
                    if (rol == null) rol = "usuario";
                } catch (SQLException ignored) {}
                
                try {
                    activo = rs.getBoolean("activo");
                } catch (SQLException ignored) {}
                
                try {
                    fechaCreacion = rs.getTimestamp("fecha_creacion");
                } catch (SQLException ignored) {}
                
                return new Usuario(id, rs.getString("email"), rs.getString("contrasena"), rol, activo, fechaCreacion);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener usuario por email: " + e.getMessage());
        }
        return null;
    }

   
    public Usuario validarCredenciales(String email, String contrasena) {
        Usuario usuario = obtenerPorEmail(email);
        if (usuario != null && usuario.isActivo()) {
            String contrasenaAlmacenada = usuario.getContrasena();
            
            
            if (contrasenaAlmacenada != null && (contrasenaAlmacenada.startsWith("$2a$") || contrasenaAlmacenada.startsWith("$2b$"))) {
                
                if (verificarContrasena(contrasena, contrasenaAlmacenada)) {
                    return usuario;
                }
            } else {
                
                if (contrasena.equals(contrasenaAlmacenada)) {
                    System.out.println("ADVERTENCIA: Contraseña en texto plano detectada. Se recomienda encriptar las contraseñas existentes.");
                    return usuario;
                }
            }
        }
        return null;
    }

    
    public boolean crearUsuario(Usuario usuario) {
        
        String sql = "INSERT INTO usuarios (email, contrasena, rol) VALUES (?, ?, ?)";
        try (PreparedStatement pst = conexion.prepareStatement(sql)) {
            pst.setString(1, usuario.getEmail());
            pst.setString(2, encriptarContrasena(usuario.getContrasena()));
            pst.setString(3, usuario.getRol() != null ? usuario.getRol() : "usuario");
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
           
            System.out.println("Intentando insertar sin columna rol: " + e.getMessage());
            String sqlLegacy = "INSERT INTO usuarios (email, contrasena) VALUES (?, ?)";
            try (PreparedStatement pst2 = conexion.prepareStatement(sqlLegacy)) {
                pst2.setString(1, usuario.getEmail());
                pst2.setString(2, encriptarContrasena(usuario.getContrasena()));
                return pst2.executeUpdate() > 0;
            } catch (SQLException e2) {
                System.out.println("Error al crear usuario: " + e2.getMessage());
            }
        }
        return false;
    }

    
    public Usuario obtenerPorId(int id) {
        String sql = "SELECT email, contrasena, rol FROM usuarios WHERE id = ?";
        try (PreparedStatement pst = conexion.prepareStatement(sql)) {
            pst.setInt(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                String rol = rs.getString("rol");
                boolean activo = true; 
                Timestamp fechaCreacion = null;
                
                
                
                if (rol == null || rol.trim().isEmpty()) {
                rol = "usuario"; 
}
                
                
                try {
                    activo = rs.getBoolean("activo");
                } catch (SQLException ignored) {}
                
                try {
                    fechaCreacion = rs.getTimestamp("fecha_creacion");
                } catch (SQLException ignored) {}
                
                return new Usuario(id, rs.getString("email"), rs.getString("contrasena"), rol, activo, fechaCreacion);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener usuario por id: " + e.getMessage());
        }
        return null;
    }
       
    
    public boolean emailExiste(String email) {
        return obtenerPorEmail(email) != null;
    }

    
    public boolean actualizarContrasena(int id, String nuevaContrasena) {
        String sql = "UPDATE usuarios SET contrasena = ? WHERE id = ?";
        try (PreparedStatement pst = conexion.prepareStatement(sql)) {
            // Encriptar la nueva contraseña antes de guardar
            pst.setString(1, encriptarContrasena(nuevaContrasena));
            pst.setInt(2, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar contraseña: " + e.getMessage());
        }
        return false;
    }

   
    public boolean desactivarUsuario(int id) {
        String sql = "UPDATE usuarios SET activo = FALSE WHERE id = ?";
        try (PreparedStatement pst = conexion.prepareStatement(sql)) {
            pst.setInt(1, id);
            return pst.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al desactivar usuario: " + e.getMessage());
        }
        return false;
    }
}
