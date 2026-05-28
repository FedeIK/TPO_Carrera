package com.carreras;

import com.carreras.controller.CaballoController;
import com.carreras.controller.CarreraController;
import com.carreras.controller.JugadorController;
import com.carreras.dto.CarreraDTO;

public class Main {

    public static void main(String[] args) {

        JugadorController jugadorController = new JugadorController();
        CaballoController caballoController = new CaballoController();
        CarreraController carreraController = new CarreraController();

        // Crear jugador
        jugadorController.crearJugador(
                "Federico",
                "fede@mail.com"
        );

        System.out.println("===== CABALLOS DISPONIBLES =====");

        caballoController.listarCaballos().forEach(c -> {
            System.out.println(
                    c.getNombre()
                    + " | Perfil: " + c.getPerfil()
                    + " | Velocidad: " + c.getVelocidadBase()
                    + " | Resistencia: " + c.getResistencia()
            );
        });
        
        // Seleccionar caballo
        jugadorController.seleccionarCaballo(
                "fede@mail.com",
                caballoController.obtenerCaballo("Relámpago")
        );

        // Crear carrera
        CarreraDTO carrera = carreraController.crearCarrera(
                100,
                "fede@mail.com"
        );

        // Validación
        if (carrera == null) {
            System.out.println("No se pudo crear la carrera.");
            return;
        }

        // Simulación de carrera
        while (!carrera.isFinalizada()) {

            carrera = carreraController.ejecutarTurnoCarrera();

            System.out.println("===== TURNO =====");

            carrera.getCaballosParticipantes().forEach(c -> {
                System.out.println(
                        c.getNombre()
                        + " | Distancia: "
                        + c.getDistanciaRecorrida()
                        + " | Energía: "
                        + c.getEnergiaActual()
                );
            });

            System.out.println("---------------------------");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("===== RESULTADO FINAL =====");
        System.out.println("Ganador: " + carrera.getGanador());
    }
}