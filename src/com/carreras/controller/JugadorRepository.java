package com.carreras.controller;

import com.carreras.model.Jugador;
import com.carreras.model.SistemaCarreras;

import java.util.List;

public class JugadorRepository {

    private SistemaCarreras sistema = SistemaCarreras.getInstancia();

    public void guardar(Jugador jugador) {
        sistema.getJugadores().add(jugador);
    }

    public Jugador buscarPorMail(String mail) {
        return sistema.buscarJugadorPorMail(mail);
    }

    public List<Jugador> listarTodos() {
        return sistema.getJugadores();
    }
}