package com.petdaycare.servicios;

public class Hospedaje implements IServicio {

    private double precio;

    public Hospedaje(double precio) {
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
        return "Hospedaje por noches";
    }
}
