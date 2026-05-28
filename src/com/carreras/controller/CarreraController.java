package com.carreras.controller;

import com.carreras.dto.CaballoDTO;
import com.carreras.dto.CarreraDTO;
import com.carreras.model.Caballo;
import com.carreras.model.Carrera;
import com.carreras.model.Jugador;

import java.util.ArrayList;
import java.util.List;

public class CarreraController {

    private CarreraRepository repo;
    private JugadorController jugadorController;
    private Carrera carreraActual;

    public CarreraController() {
        this.repo = new CarreraRepository();
        this.jugadorController = new JugadorController();
    }

    public CarreraDTO crearCarrera(double distancia, String mailJugador) {
        Jugador jugador = jugadorController.obtenerJugador(mailJugador);

        if (jugador == null) {
            return null;
        }

        if (jugador.getCaballoSeleccionado() == null) {
            return null;
        }

        List<Caballo> caballos = obtenerCaballosParaCarrera();

        carreraActual = new Carrera(distancia, caballos, jugador);
        carreraActual.iniciarCarrera();

        repo.guardar(carreraActual);

        return convertirADTO(carreraActual);
    }

    private List<Caballo> obtenerCaballosParaCarrera() {
        CaballoRepository caballoRepo = new CaballoRepository();
        return caballoRepo.listarTodos();
    }

    // Método pensado para el Timer de Swing:
    // cada llamada representa un tick o turno de carrera.
    public CarreraDTO ejecutarTurnoCarrera() {
        if (carreraActual == null) {
            return null;
        }

        if (!carreraActual.estaFinalizada()) {
            carreraActual.simularTurno();
        }

        if (carreraActual.estaFinalizada()) {
            asignarPuntaje();
        }

        return convertirADTO(carreraActual);
    }

    public int asignarPuntaje() {
        if (carreraActual == null || !carreraActual.estaFinalizada()) {
            return 0;
        }

        Jugador jugador = carreraActual.getJugadorParticipante();
        int puntos = carreraActual.calcularPuntajeJugador();

        jugadorController.actualizarPuntaje(jugador, puntos);

        return puntos;
    }

    public CarreraDTO obtenerResultados() {
        if (carreraActual == null) {
            return null;
        }

        return convertirADTO(carreraActual);
    }

    public void guardarCarrera(Carrera carrera) {
        repo.guardar(carrera);
    }

    private CarreraDTO convertirADTO(Carrera carrera) {
        List<CaballoDTO> caballosDTO = new ArrayList<>();

        for (Caballo caballo : carrera.getCaballosParticipantes()) {
            caballosDTO.add(new CaballoDTO(
                    caballo.getNombre(),
                    caballo.getVelocidadBase(),
                    caballo.getResistencia(),
                    caballo.getEnergiaActual(),
                    caballo.getDistanciaRecorrida(),
                    caballo.getPerfil()
            ));
        }

        String ganador = null;

        if (carrera.getGanador() != null) {
            ganador = carrera.getGanador().getNombre();
        }

        return new CarreraDTO(
                carrera.getDistanciaTotal(),
                carrera.estaFinalizada(),
                caballosDTO,
                ganador,
                carrera.getFechaHoraInicio().toString()
        );
    }
}