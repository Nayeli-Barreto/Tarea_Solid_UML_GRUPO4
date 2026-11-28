package com.petdaycare.servicios;

import java.util.ArrayList;
import java.util.List;

public class Paquete implements IServicio {

    private int id;
    private String nombre;
    private String tipo;
    private double descuento;
    private List<IServicio> servicios = new ArrayList<>();

    public Paquete(int id, String nombre, String tipo, double descuento) {
        this.id = id;
        this.nombre = nombre;
        this.tipo = tipo;
        this.descuento = descuento;
    }

    public void agregarServicio(IServicio servicio) {
        servicios.add(servicio);
    }

    @Override
    public double calcularPrecio() {
        double total = 0;
        for (IServicio s : servicios) {
            total += s.calcularPrecio();
        }
        return total * (1 - descuento);
    }

    @Override
    public boolean verificarDisponibilidad() {
        for (IServicio s : servicios) {
            if (!s.verificarDisponibilidad()) {
                return false;
            }
        }
        return true;
    }

    @Override
    public String obtenerDescripcion() {
        return "Paquete " + nombre + " (" + servicios.size() + " servicios)";
    }
}
