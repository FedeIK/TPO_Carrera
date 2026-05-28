package com.carreras.controller;

import com.carreras.dto.CaballoDTO;
import com.carreras.model.Caballo;

import java.util.ArrayList;
import java.util.List;

public class CaballoController {

    private CaballoRepository repo;

    public CaballoController() {
        this.repo = new CaballoRepository();
    }

    public List<CaballoDTO> listarCaballos() {
        List<CaballoDTO> dtos = new ArrayList<>();

        for (Caballo caballo : repo.listarTodos()) {
            dtos.add(convertirADTO(caballo));
        }

        return dtos;
    }

    public Caballo obtenerCaballo(String nombre) {
        return repo.buscarPorNombre(nombre);
    }

    public void guardarCaballo(Caballo caballo) {
        repo.guardar(caballo);
    }
    
    public CaballoDTO crearCaballo(String nombre, 
    		double velocidadBase,
            double resistencia,
            String perfil) {
    	
    	Caballo existente = repo.buscarPorNombre(nombre);
    	
    	if (existente != null) {
    		return convertirADTO(existente);
    	}

    	Caballo caballo = new Caballo(
    			nombre,
    			velocidadBase,
    			resistencia,
    			perfil
    	);
    	
    	repo.guardar(caballo);

    	return convertirADTO(caballo);
}


    private CaballoDTO convertirADTO(Caballo caballo) {
        return new CaballoDTO(
                caballo.getNombre(),
                caballo.getVelocidadBase(),
                caballo.getResistencia(),
                caballo.getEnergiaActual(),
                caballo.getDistanciaRecorrida(),
                caballo.getPerfil()
        );
    }
}