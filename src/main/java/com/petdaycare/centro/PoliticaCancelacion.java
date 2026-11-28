package com.petdaycare.centro;

public class PoliticaCancelacion {

    private int id;
    private int tiempoLimiteHoras;
    private double porcentajeReembolso;
    private String descripcion;

    public PoliticaCancelacion(int id, int tiempoLimiteHoras, double porcentajeReembolso, String descripcion) {
        this.id = id;
        this.tiempoLimiteHoras = tiempoLimiteHoras;
        this.porcentajeReembolso = porcentajeReembolso;
        this.descripcion = descripcion;
    }

    public double calcularReembolso(double monto) {
        return monto * porcentajeReembolso / 100;
    }

    public boolean esCancelable(int horasAntes) {
        return horasAntes >= tiempoLimiteHoras;
    }
}
