package com.ejemplo.dao;

import com.ejemplo.model.Genero;
import com.ejemplo.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GeneroDAO {

    
    public boolean insertar(Genero genero) {
        String sql = "INSERT INTO generos (nombre) VALUES (?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, genero.getNombre());
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar género: " + e.getMessage());
            return false;
        }
    }

    
    public List<Genero> obtenerTodos() {
        List<Genero> generos = new ArrayList<>();
        String sql = "SELECT * FROM generos";
        
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Genero g = new Genero();
                g.setId(rs.getInt("id"));
                g.setNombre(rs.getString("nombre"));
                generos.add(g);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener géneros: " + e.getMessage());
        }
        return generos;
    }

    
    public Genero obtenerPorId(int id) {
        String sql = "SELECT * FROM generos WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Genero g = new Genero();
                g.setId(rs.getInt("id"));
                g.setNombre(rs.getString("nombre"));
                return g;
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener género: " + e.getMessage());
        }
        return null;
    }

    
    public boolean actualizar(Genero genero) {
        String sql = "UPDATE generos SET nombre = ? WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, genero.getNombre());
            pstmt.setInt(2, genero.getId());
            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar género: " + e.getMessage());
            return false;
        }
    }

    
    public boolean eliminar(int id) {
        String sql = "DELETE FROM generos WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar género: " + e.getMessage());
            return false;
        }
    }
}
