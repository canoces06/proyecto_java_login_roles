package com.ejemplo.model;

public class Funcionario {
    private int id;
    private String documento;
    private String nombres;
    private String apellidos;
    private String correo;
    private int idTipoIdentificacion;
    private int idGenero;

    public Funcionario() {
    }

    public Funcionario(String documento, String nombres, String apellidos, String correo, int idTipoIdentificacion, int idGenero) {
        this.documento = documento;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.correo = correo;
        this.idTipoIdentificacion = idTipoIdentificacion;
        this.idGenero = idGenero;
    }

    // implementamos getters y setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public int getIdTipoIdentificacion() {
        return idTipoIdentificacion;
    }
    public int getIdGenero() {
        return idGenero;
    }
    public void setIdTipoIdentificacion(int idTipoIdentificacion) {
        this.idTipoIdentificacion = idTipoIdentificacion;
    }

    public void setIdGenero(int idGenero) {
        this.idGenero = idGenero;
    }


    @Override
    public String toString() {
        return "Funcionario{" +
                "id=" + id +
                ", documento='" + documento + '\'' +
                ", nombres='" + nombres + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", correo='" + correo + '\'' +
                ", idTipoIdentificacion=" + idTipoIdentificacion +
                ", idGenero=" + idGenero +
                '}';
    }
}
