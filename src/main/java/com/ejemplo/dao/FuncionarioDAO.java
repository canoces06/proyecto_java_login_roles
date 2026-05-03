package com.ejemplo.dao;

import com.ejemplo.model.Funcionario;
import com.ejemplo.util.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    // CREATE - Insertar un nuevo funcionario
    public boolean insertar(Funcionario funcionario) {
        String sql = "INSERT INTO funcionarios (documento, nombres, apellidos, correo, id_tipo_identificacion, id_genero) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, funcionario.getDocumento());
            pstmt.setString(2, funcionario.getNombres());
            pstmt.setString(3, funcionario.getApellidos());
            pstmt.setString(4, funcionario.getCorreo());
            pstmt.setInt(5, funcionario.getIdTipoIdentificacion());
            pstmt.setInt(6, funcionario.getIdGenero());
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar funcionario: " + e.getMessage());
            return false;
        }
    }

    
    public List<Funcionario> obtenerTodos() {
        List<Funcionario> funcionarios = new ArrayList<>();
        String sql = "SELECT * FROM funcionarios";
        
        try (Connection conn = ConexionBD.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id"));
                f.setDocumento(rs.getString("documento"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setCorreo(rs.getString("correo"));
                f.setIdTipoIdentificacion(rs.getInt("id_tipo_identificacion"));
                f.setIdGenero(rs.getInt("id_genero"));
                funcionarios.add(f);
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener funcionarios: " + e.getMessage());
        }
        return funcionarios;
    }

    
    public Funcionario obtenerPorId(int id) {
        String sql = "SELECT * FROM funcionarios WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id"));
                f.setDocumento(rs.getString("documento"));
                f.setNombres(rs.getString("nombres"));
                f.setApellidos(rs.getString("apellidos"));
                f.setCorreo(rs.getString("correo"));
                f.setIdTipoIdentificacion(rs.getInt("id_tipo_identificacion"));
                f.setIdGenero(rs.getInt("id_genero"));
                return f;
            }
        } catch (SQLException e) {
            System.out.println("Error al obtener funcionario: " + e.getMessage());
        }
        return null;
    }

    
    public boolean actualizar(Funcionario funcionario) {
        String sql = "UPDATE funcionarios SET documento = ?, nombres = ?, apellidos = ?, correo = ?, id_tipo_identificacion = ?, id_genero = ? WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, funcionario.getDocumento());
            pstmt.setString(2, funcionario.getNombres());
            pstmt.setString(3, funcionario.getApellidos());
            pstmt.setString(4, funcionario.getCorreo());
            pstmt.setInt(5, funcionario.getIdTipoIdentificacion());
            pstmt.setInt(6, funcionario.getIdGenero());
            pstmt.setInt(7, funcionario.getId());

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar funcionario: " + e.getMessage());
            return false;
        }
    }

    
    public boolean eliminar(int id) {
        String sql = "DELETE FROM funcionarios WHERE id = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar funcionario: " + e.getMessage());
            return false;
        }
    }
}
