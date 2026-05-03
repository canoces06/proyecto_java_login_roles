package com.ejemplo.service;

import com.ejemplo.model.TipoIdentificacion;
import com.ejemplo.dao.TipoIdentificacionDAO;
import java.util.List;

public class TipoIdentificacionService {
    private TipoIdentificacionDAO dao;

    public TipoIdentificacionService() {
        this.dao = new TipoIdentificacionDAO();
    }

    public boolean crearTipoIdentificacion(TipoIdentificacion tipoId) {
        if (validar(tipoId)) {
            return dao.insertar(tipoId);
        }
        return false;
    }

    public List<TipoIdentificacion> listarTiposIdentificacion() {
        return dao.obtenerTodos();
    }

    public TipoIdentificacion obtenerTipoIdentificacion(int id) {
        return dao.obtenerPorId(id);
    }

    public boolean actualizarTipoIdentificacion(TipoIdentificacion tipoId) {
        if (validar(tipoId)) {
            return dao.actualizar(tipoId);
        }
        return false;
    }

    public boolean eliminarTipoIdentificacion(int id) {
        return dao.eliminar(id);
    }

    private boolean validar(TipoIdentificacion tipoId) {
        if (tipoId.getNombre() == null || tipoId.getNombre().trim().isEmpty()) {
            System.out.println("El nombre del tipo de identificación es requerido");
            return false;
        }
        return true;
    }
}
