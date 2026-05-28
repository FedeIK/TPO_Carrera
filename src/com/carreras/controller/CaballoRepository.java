package com.carreras.controller;

import com.carreras.model.Caballo;
import com.carreras.model.SistemaCarreras;

import java.util.List;

public class CaballoRepository {

    private SistemaCarreras sistema = SistemaCarreras.getInstancia();

    public void guardar(Caballo caballo) {
        sistema.obtenerCaballosDisponibles().add(caballo);
    }

    public List<Caballo> listarTodos() {
        return sistema.obtenerCaballosDisponibles();
    }

    public Caballo buscarPorNombre(String nombre) {
        return sistema.obtenerCaballoPorNombre(nombre);
    }
}