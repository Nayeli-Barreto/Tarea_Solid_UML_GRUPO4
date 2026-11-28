package com.petdaycare.centro;

import com.petdaycare.reserva.Reserva;

public class Incidente {

    private int id;
    private String descripcion;
    private EstadoIncidente estado = EstadoIncidente.ABIERTO;
    private Reserva reserva;

    public Incidente(int id, Reserva reserva, String descripcion) {
        this.id = id;
        this.reserva = reserva;
        this.descripcion = descripcion;
    }

    public void reportar() {
        System.out.println("Incidente reportado: " + descripcion);
    }

    public String consultarDetalle() {
        return "Incidente " + id + " (" + estado + "): " + descripcion;
    }

    public void registrarSolucion(String solucion) {
        estado = EstadoIncidente.EN_PROCESO;
    }

    public void rechazarSolucion() {
        estado = EstadoIncidente.ABIERTO; // sigue abierto
    }

    public void resolver() {
        if (estado != EstadoIncidente.ESCALADO) {
            estado = EstadoIncidente.RESUELTO;
        }
    }

    public void escalar() {
        if (estado != EstadoIncidente.RESUELTO && estado != EstadoIncidente.ESCALADO) {
            estado = EstadoIncidente.ESCALADO;
        }
    }

    public EstadoIncidente getEstado() {
        return estado;
    }
}
