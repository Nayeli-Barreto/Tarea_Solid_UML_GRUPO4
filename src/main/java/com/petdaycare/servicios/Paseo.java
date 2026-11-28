package com.petdaycare.servicios;

public class Paseo implements IServicio {

    private double precio;

    public Paseo(double precio) {
        this.precio = precio;
    }

    @Override
    public double calcularPrecio() {
        return precio;
    }

    @Override
    public boolean verificarDisponibilidad() {
        return true; // logica minima: se asume disponible
    }

    @Override
    public String obtenerDescripcion() {
        return "Paseo de mascotas";
    }
}
