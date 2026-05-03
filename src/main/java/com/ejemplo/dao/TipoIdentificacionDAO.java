package com.ejemplo.dao;

import com.ejemplo.model.TipoIdentificacion;
import com.ejemplo.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipoIdentificacionDAO {

    // CREATE - aqui insertamos un nuevo tipo de identificación
    public boolean insertar(TipoIdentificacion tipoId) {
        String sql = "INSERT INTO tipos_identificacion (nombre, descripcion) VALUES (?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, tipoId.getNombre());
            pstmt.setString(2, tipoId.getDescripcion());
            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar tipo de identificación: " + e.getMessage());
            return false;
        }
    }

    // READ - obtenemos todos los tipos de identificación
    public List<TipoIdentificacion> obtenerTodos() {
        List<TipoIdentificacion> tipos = new ArrayList<>();
        String sql = "SELECT * FROM tipos_identificacion";
        
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                TipoIdentificacion t = new TipoIdentificacion();
                t.setId(rs.getInt("id"));
                t.setNombre(rs.getString("nombre"));
                t.setDescripcion(rs.getString("descripcion"));
                tipos.add(t);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener tipos de identificación: " + e.getMessage());
        }
        return tipos;
    }

    // READ - obtenemos tipo de identificación por id
    public TipoIdentificacion obtenerPorId(int id) {
        String sql = "SELECT * FROM tipos_identificacion WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                TipoIdentificacion t = new TipoIdentificacion();
                t.setId(rs.getInt("id"));
                t.setNombre(rs.getString("nombre"));
                t.setDescripcion(rs.getString("descripcion"));
                return t;
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener tipo de identificación: " + e.getMessage());
        }
        return null;
    }

    // UPDATE - actualizamos un tipo de identificación
    public boolean actualizar(TipoIdentificacion tipoId) {
        String sql = "UPDATE tipos_identificacion SET nombre = ?, descripcion = ? WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, tipoId.getNombre());
            pstmt.setString(2, tipoId.getDescripcion());
            pstmt.setInt(3, tipoId.getId());
            
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar tipo de identificación: " + e.getMessage());
            return false;
        }
    }

    // DELETE - eliminamos un tipo de identificación
    public boolean eliminar(int id) {
        String sql = "DELETE FROM tipos_identificacion WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar tipo de identificación: " + e.getMessage());
            return false;
        }
    }
}
