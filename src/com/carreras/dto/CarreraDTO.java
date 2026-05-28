package com.carreras.dto;

import java.util.List;

public class CarreraDTO {

    private double distanciaTotal;
    private boolean finalizada;
    private List<CaballoDTO> caballosParticipantes;
    private String ganador;
    private String fechaHoraInicio;

    public CarreraDTO(double distanciaTotal, boolean finalizada,
                      List<CaballoDTO> caballosParticipantes,
                      String ganador,
                      String fechaHoraInicio) {
        this.distanciaTotal = distanciaTotal;
        this.finalizada = finalizada;
        this.caballosParticipantes = caballosParticipantes;
        this.ganador = ganador;
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public double getDistanciaTotal() {
        return distanciaTotal;
    }

    public boolean isFinalizada() {
        return finalizada;
    }

    public List<CaballoDTO> getCaballosParticipantes() {
        return caballosParticipantes;
    }

    public String getGanador() {
        return ganador;
    }

    public String getFechaHoraInicio() {
        return fechaHoraInicio;
    }
}