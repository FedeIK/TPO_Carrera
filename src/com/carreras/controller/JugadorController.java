package com.carreras.controller;

import com.carreras.dto.JugadorDTO;
import com.carreras.model.Caballo;
import com.carreras.model.Jugador;
import com.carreras.model.SistemaCarreras;

public class JugadorController {

    private JugadorRepository repo;

    public JugadorController() {
        this.repo = new JugadorRepository();
    }

    public JugadorDTO crearJugador(String nombre, String mail) {
        Jugador existente = repo.buscarPorMail(mail);

        if (existente != null) {
            return convertirADTO(existente);
        }

        Jugador jugador = SistemaCarreras.getInstancia().registrarJugador(nombre, mail);
        return convertirADTO(jugador);
    }

    public Jugador obtenerJugador(String mail) {
        return repo.buscarPorMail(mail);
    }

    public void guardarJugador(Jugador jugador) {
        repo.guardar(jugador);
    }

    public void actualizarPuntaje(Jugador jugador, int puntos) {
        jugador.sumarPuntos(puntos);
    }

    public JugadorDTO seleccionarCaballo(String mail, Caballo caballo) {
        Jugador jugador = repo.buscarPorMail(mail);

        if (jugador == null) {
            return null;
        }

        jugador.seleccionarCaballo(caballo);
        return convertirADTO(jugador);
    }

    private JugadorDTO convertirADTO(Jugador jugador) {
        String nombreCaballo = null;

        if (jugador.getCaballoSeleccionado() != null) {
            nombreCaballo = jugador.getCaballoSeleccionado().getNombre();
        }

        return new JugadorDTO(
                jugador.getNombre(),
                jugador.getMail(),
                jugador.getPuntajeAcumulado(),
                nombreCaballo
        );
    }
}