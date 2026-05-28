package com.carreras.model;

public class Jugador {

    private String nombre;
    private String mail;
    private int puntajeAcumulado;
    private Caballo caballoSeleccionado;
    private boolean esIA;

    public Jugador(String nombre, String mail) {
        this.nombre = nombre;
        this.mail = mail;
        this.puntajeAcumulado = 0;
        this.esIA = false;
    }

    public void seleccionarCaballo(Caballo caballo) {
        this.caballoSeleccionado = caballo;
    }

    public void sumarPuntos(int puntos) {
        this.puntajeAcumulado += puntos;
    }

    public String getNombre() {
        return nombre;
    }

    public String getMail() {
        return mail;
    }

    public int getPuntajeAcumulado() {
        return puntajeAcumulado;
    }

    public Caballo getCaballoSeleccionado() {
        return caballoSeleccionado;
    }

    public boolean isEsIA() {
        return esIA;
    }
}
