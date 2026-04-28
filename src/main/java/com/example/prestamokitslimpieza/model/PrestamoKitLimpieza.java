package com.example.prestamokitslimpieza.model;

public class PrestamoKitLimpieza {
    private String nombreSolicitante;
    private String cantidadKits;
    private String estadoPrestamo;

    public PrestamoKitLimpieza(String nombreSolicitante, String cantidadKits, String estadoPrestamo) {
        this.nombreSolicitante = nombreSolicitante;
        this.cantidadKits = cantidadKits;
        this.estadoPrestamo = estadoPrestamo;
    }

    public String getNombreSolicitante() {
        return nombreSolicitante;
    }

    public void setNombreSolicitante(String nombreSolicitante) {
        this.nombreSolicitante = nombreSolicitante;
    }

    public String getCantidadKits() {
        return cantidadKits;
    }

    public void setCantidadKits(String cantidadKits) {
        this.cantidadKits = cantidadKits;
    }

    public String getEstadoPrestamo() {
        return estadoPrestamo;
    }

    public void setEstadoPrestamo(String estadoPrestamo) {
        this.estadoPrestamo = estadoPrestamo;
    }

    @Override
    public String toString() {
        return nombreSolicitante + " | " + cantidadKits + " | " + estadoPrestamo;
    }
}
