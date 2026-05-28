package com.carreras.model;

import java.util.ArrayList;
import java.util.List;

public class SistemaCarreras {

    private static SistemaCarreras instancia;

    private List<Jugador> jugadores;
    private List<Caballo> caballosDisponibles;
    private List<Carrera> carreras;

    private SistemaCarreras() {
        jugadores = new ArrayList<>();
        caballosDisponibles = new ArrayList<>();
        carreras = new ArrayList<>();
        cargarCaballosIniciales();
    }

    // Singleton:
    // Existe una única instancia central del sistema.
    public static SistemaCarreras getInstancia() {
        if (instancia == null) {
            instancia = new SistemaCarreras();
        }
        return instancia;
    }

    private void cargarCaballosIniciales() {
        caballosDisponibles.add(new Caballo("Relámpago", 18, 4, "VELOZ"));
        caballosDisponibles.add(new Caballo("Trueno", 14, 8, "RESISTENTE"));
        caballosDisponibles.add(new Caballo("Pegaso", 16, 6, "EQUILIBRADO"));
        caballosDisponibles.add(new Caballo("Tornado", 17, 5, "VELOZ"));
        caballosDisponibles.add(new Caballo("Fénix", 15, 7, "RESISTENTE"));
        caballosDisponibles.add(new Caballo("Centella", 16, 6, "EQUILIBRADO"));
        caballosDisponibles.add(new Caballo("Rayo", 19, 3, "VELOZ"));
        caballosDisponibles.add(new Caballo("Titán", 13, 9, "RESISTENTE"));
    }

    public Jugador registrarJugador(String nombre, String mail) {
        Jugador jugador = new Jugador(nombre, mail);
        jugadores.add(jugador);
        return jugador;
    }

    public Jugador buscarJugadorPorMail(String mail) {
        for (Jugador jugador : jugadores) {
            if (jugador.getMail().equalsIgnoreCase(mail)) {
                return jugador;
            }
        }
        return null;
    }

    public Caballo obtenerCaballoPorNombre(String nombre) {
        for (Caballo caballo : caballosDisponibles) {
            if (caballo.getNombre().equalsIgnoreCase(nombre)) {
                return caballo;
            }
        }
        return null;
    }

    public List<Caballo> obtenerCaballosDisponibles() {
        return caballosDisponibles;
    }

    public void guardarCarrera(Carrera carrera) {
        carreras.add(carrera);
    }

    public List<Carrera> getCarreras() {
        return carreras;
    }

    public List<Jugador> getJugadores() {
        return jugadores;
    }
}