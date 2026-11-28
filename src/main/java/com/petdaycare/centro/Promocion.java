package com.petdaycare.centro;

import java.util.Date;

public class Promocion {

    private int id;
    private String nombre;
    private double descuento;
    private Date fechaInicio;
    private Date fechaFin;

    public Promocion(int id, String nombre, double descuento, Date fechaInicio, Date fechaFin) {
        this.id = id;
        this.nombre = nombre;
        this.descuento = descuento;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
    }

    public double aplicarPromocion(double precio) {
        return precio * (1 - descuento);
    }
}
