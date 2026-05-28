package com.carreras.model;

public class Caballo {

    private String nombre;
    private double velocidadBase;
    private double resistencia;
    private double energiaActual;
    private double distanciaRecorrida;
    private String perfil;

    public Caballo(String nombre, double velocidadBase, double resistencia, String perfil) {
        this.nombre = nombre;
        this.velocidadBase = velocidadBase;
        this.resistencia = resistencia;
        this.perfil = perfil;
        this.energiaActual = 100;
        this.distanciaRecorrida = 0;
    }

    // GRASP Information Expert:
    // Caballo calcula su propio avance porque conoce su velocidad, energía y resistencia.
    public void avanzar(double distanciaRestante) {
        double factorEnergia = energiaActual / 100.0;
        double avance = velocidadBase * factorEnergia;

        if (perfil.equalsIgnoreCase("VELOZ")) {
            if (energiaActual > 60) {
                avance *= 1.30;
            } else {
                avance *= 0.75;
            }
        } else if (perfil.equalsIgnoreCase("RESISTENTE")) {
            if (energiaActual < 50) {
                avance *= 1.15;
            }
        } else if (perfil.equalsIgnoreCase("EQUILIBRADO")) {
            avance *= 1.0;
        }

        if (avance > distanciaRestante) {
            avance = distanciaRestante;
        }

        distanciaRecorrida += avance;
        disminuirEnergia();
    }

    public void disminuirEnergia() {
        energiaActual -= (10 - resistencia);

        if (energiaActual < 0) {
            energiaActual = 0;
        }
    }

    public void reiniciarAtributos() {
        energiaActual = 100;
        distanciaRecorrida = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public double getVelocidadBase() {
        return velocidadBase;
    }

    public double getResistencia() {
        return resistencia;
    }

    public double getEnergiaActual() {
        return energiaActual;
    }

    public double getDistanciaRecorrida() {
        return distanciaRecorrida;
    }

    public String getPerfil() {
        return perfil;
    }
}
