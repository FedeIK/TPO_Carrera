package com.carreras.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Carrera {

    private double distanciaTotal;
    private boolean finalizada;
    private List<Caballo> caballosParticipantes;
    private Jugador jugadorParticipante;
    private Date fechaHoraInicio;
    private Caballo ganador;

    public Carrera(double distanciaTotal, List<Caballo> caballosParticipantes, Jugador jugadorParticipante) {
        this.distanciaTotal = distanciaTotal;
        this.caballosParticipantes = caballosParticipantes;
        this.jugadorParticipante = jugadorParticipante;
        this.fechaHoraInicio = new Date();
        this.finalizada = false;
        this.ganador = null;
    }

    public void iniciarCarrera() {
        for (Caballo caballo : caballosParticipantes) {
            caballo.reiniciarAtributos();
        }
        finalizada = false;
        ganador = null;
    }

    // GRASP Information Expert:
    // Carrera simula el turno porque conoce la distancia total y los caballos participantes.
    public void simularTurno() {
        if (finalizada) {
            return;
        }

        for (Caballo caballo : caballosParticipantes) {
            double distanciaRestante = distanciaTotal - caballo.getDistanciaRecorrida();
            caballo.avanzar(distanciaRestante);
        }

        verificarFinalizacion();
    }

    public boolean verificarFinalizacion() {
        for (Caballo caballo : caballosParticipantes) {
            if (caballo.getDistanciaRecorrida() >= distanciaTotal) {
                ganador = determinarGanador();
                finalizada = true;
                return true;
            }
        }
        return false;
    }

    public Caballo determinarGanador() {
        Caballo mejorCaballo = caballosParticipantes.get(0);

        for (Caballo caballo : caballosParticipantes) {
            if (caballo.getDistanciaRecorrida() > mejorCaballo.getDistanciaRecorrida()) {
                mejorCaballo = caballo;
            }
        }

        return mejorCaballo;
    }

    public int calcularPuntajeJugador() {
        Caballo caballoJugador = jugadorParticipante.getCaballoSeleccionado();

        if (caballoJugador == null) {
            return 0;
        }

        if (ganador != null && ganador.equals(caballoJugador)) {
            return 100;
        }

        List<Caballo> ordenados = new ArrayList<>(caballosParticipantes);
        ordenados.sort((c1, c2) -> Double.compare(c2.getDistanciaRecorrida(), c1.getDistanciaRecorrida()));

        if (ordenados.size() > 1 && ordenados.get(1).equals(caballoJugador)) {
            return 50;
        }

        return 10;
    }

    public boolean estaFinalizada() {
        return finalizada;
    }

    public double getDistanciaTotal() {
        return distanciaTotal;
    }

    public List<Caballo> getCaballosParticipantes() {
        return caballosParticipantes;
    }

    public Jugador getJugadorParticipante() {
        return jugadorParticipante;
    }

    public Date getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public Caballo getGanador() {
        return ganador;
    }
}