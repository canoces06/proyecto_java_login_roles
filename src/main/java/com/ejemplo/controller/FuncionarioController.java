package com.ejemplo.controller;

import com.ejemplo.model.Funcionario;
import com.ejemplo.model.Genero;
import com.ejemplo.model.TipoIdentificacion;
import com.ejemplo.service.FuncionarioService;
import com.ejemplo.service.GeneroService;
import com.ejemplo.service.TipoIdentificacionService;
import java.util.List;

public class FuncionarioController {
    private FuncionarioService service;
    private GeneroService generoService;
    private TipoIdentificacionService tipoIdService;

    public FuncionarioController() {
        this.service = new FuncionarioService();
        this.generoService = new GeneroService();
        this.tipoIdService = new TipoIdentificacionService();
    }

    public boolean crearFuncionario(Funcionario funcionario) {
        return service.crearFuncionario(funcionario);
    }

    public List<Funcionario> listarFuncionarios() {
        return service.listarFuncionarios();
    }

    public Funcionario obtenerFuncionario(int id) {
        return service.obtenerFuncionario(id);
    }

    public boolean actualizarFuncionario(Funcionario funcionario) {
        return service.actualizarFuncionario(funcionario);
    }

    public boolean eliminarFuncionario(int id) {
        return service.eliminarFuncionario(id);
    }

    public List<TipoIdentificacion> listarTiposIdentificacion() {
        return tipoIdService.listarTiposIdentificacion();
    }

    public List<Genero> listarGeneros() {
        return generoService.listarGeneros();
    }

}
