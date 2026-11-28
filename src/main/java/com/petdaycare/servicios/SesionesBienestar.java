package com.petdaycare.servicios;

public class SesionesBienestar implements IServicio {

    private double precio;

    public SesionesBienestar(double precio) {
        this.precio = precio;
    }

    @Override
    public double calcularPrecio() {
        return precio;
    }

    @Override
    public boolean verificarDisponibilidad() {
        return true;
    }

    @Override
    public String obtenerDescripcion() {
        return "Sesion de bienestar";
    }
}
