package com.petdaycare.mascota;

import java.util.Date;

public class AlertaSalud {

    private int id;
    private String tipo;
    private String descripcion;
    private Date fecha;
    private boolean atendida;

    public AlertaSalud(int id, String tipo, String descripcion) {
        this.id = id;
        this.tipo = tipo;
        this.descripcion = descripcion;
    }

    public void registrar() {
        this.fecha = new Date();
        System.out.println("Alerta de salud registrada: " + tipo);
    }

    public void marcarAtendida() {
        this.atendida = true;
    }

    public boolean isAtendida() {
        return atendida;
    }
}
