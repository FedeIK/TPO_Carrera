package com.carreras.controller;

import com.carreras.model.Carrera;
import com.carreras.model.SistemaCarreras;

import java.util.List;

public class CarreraRepository {

    private SistemaCarreras sistema = SistemaCarreras.getInstancia();

    public void guardar(Carrera carrera) {
        sistema.guardarCarrera(carrera);
    }

    public List<Carrera> listarTodas() {
        return sistema.getCarreras();
    }
}