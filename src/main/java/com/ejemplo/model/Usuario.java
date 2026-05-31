package com.ejemplo.model;

import java.sql.Timestamp;

public class Usuario {
    private int id;
    private String email;
    private String contrasena;
    private String rol;
    private boolean activo;
    private Timestamp fechaCreacion;

    public Usuario() {
    }

    public Usuario(String email, String contrasena, String rol) {
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
        this.activo = true;
    }

    public Usuario(int id, String email, String contrasena, String rol, boolean activo, Timestamp fechaCreacion) {
        this.id = id;
        this.email = email;
        this.contrasena = contrasena;
        this.rol = rol;
        this.activo = activo;
        this.fechaCreacion = fechaCreacion;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public Timestamp getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(Timestamp fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public boolean isAdmin() {
        return "admin".equals(rol);
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "id=" + id +
                ", email='" + email + '\'' +
                ", rol='" + rol + '\'' +
                ", activo=" + activo +
                ", fechaCreacion=" + fechaCreacion +
                '}';
    }
}
