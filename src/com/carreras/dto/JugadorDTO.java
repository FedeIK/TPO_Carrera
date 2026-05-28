package com.carreras.dto;

public class JugadorDTO {

    private String nombre;
    private String mail;
    private int puntajeAcumulado;
    private String caballoSeleccionado;

    public JugadorDTO(String nombre, String mail, int puntajeAcumulado, String caballoSeleccionado) {
        this.nombre = nombre;
        this.mail = mail;
        this.puntajeAcumulado = puntajeAcumulado;
        this.caballoSeleccionado = caballoSeleccionado;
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

    public String getCaballoSeleccionado() {
        return caballoSeleccionado;
    }
}