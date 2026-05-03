package com.ejemplo.service;

import com.ejemplo.model.Funcionario;
import com.ejemplo.dao.FuncionarioDAO;
import java.util.List;

public class FuncionarioService {
    private FuncionarioDAO dao;

    public FuncionarioService() {
        this.dao = new FuncionarioDAO();
    }

    public boolean crearFuncionario(Funcionario funcionario) {
        if (validar(funcionario)) {
            return dao.insertar(funcionario);
        }
        return false;
    }

    public List<Funcionario> listarFuncionarios() {
        return dao.obtenerTodos();
    }

    public Funcionario obtenerFuncionario(int id) {
        return dao.obtenerPorId(id);
    }

    public boolean actualizarFuncionario(Funcionario funcionario) {
        if (validar(funcionario)) {
            return dao.actualizar(funcionario);
        }
        return false;
    }

    public boolean eliminarFuncionario(int id) {
        return dao.eliminar(id);
    }

    private boolean validar(Funcionario funcionario) {
        if (funcionario.getDocumento() == null || funcionario.getDocumento().trim().isEmpty()) {
            System.out.println("El documento es requerido");
            return false;
        }
        if (funcionario.getNombres() == null || funcionario.getNombres().trim().isEmpty()) {
            System.out.println("El nombre es requerido");
            return false;
        }
        if (funcionario.getApellidos() == null || funcionario.getApellidos().trim().isEmpty()) {
            System.out.println("El apellido es requerido");
            return false;
        }
        /* if (funcionario.getCorreo() == null || funcionario.getCorreo().trim().isEmpty()) {
            System.out.println("El correo es requerido");
            return false;
        } */
        if (funcionario.getIdTipoIdentificacion() <= 0) {
            System.out.println("Tipo de identificación inválido");
            return false;
        }
        if (funcionario.getIdGenero() <= 0) {
            System.out.println("Género inválido");
            return false;
        }
        //como en la base de datos tengo el campo de correo como no obligatorio, no puedo validar que el correo sea requerido, por eso lo comento, pero si se quisiera validar, se podría descomentar el bloque de código.
        /* if (funcionario.getCorreo() == null || funcionario.getCorreo().trim().isEmpty()) {
            System.out.println("El correo es requerido");
            return false;
        } */
        return true;
    }
}

