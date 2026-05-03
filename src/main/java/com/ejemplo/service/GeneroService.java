package com.ejemplo.service;

import com.ejemplo.model.Genero;
import com.ejemplo.dao.GeneroDAO;
import java.util.List;

public class GeneroService {
    private GeneroDAO dao;

    public GeneroService() {
        this.dao = new GeneroDAO();
    }

    public boolean crearGenero(Genero genero) {
        if (validar(genero)) {
            return dao.insertar(genero);
        }
        return false;
    }

    public List<Genero> listarGeneros() {
        return dao.obtenerTodos();
    }

    public Genero obtenerGenero(int id) {
        return dao.obtenerPorId(id);
    }

    public boolean actualizarGenero(Genero genero) {
        if (validar(genero)) {
            return dao.actualizar(genero);
        }
        return false;
    }

    public boolean eliminarGenero(int id) {
        return dao.eliminar(id);
    }

    private boolean validar(Genero genero) {
        if (genero.getNombre() == null || genero.getNombre().trim().isEmpty()) {
            System.out.println("El nombre del género es requerido");
            return false;
        }
        return true;
    }
}
