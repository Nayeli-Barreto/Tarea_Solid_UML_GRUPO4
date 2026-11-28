package com.petdaycare.mascota;

import java.util.ArrayList;
import java.util.List;

public class Mascota {

    private int id;
    private String nombre;
    private String especie;
    private String raza;
    private String tamano;
    private int edad;
    private List<String> necesidadesEspeciales = new ArrayList<>();
    private List<String> preferenciasTrato = new ArrayList<>();
    private List<AlertaSalud> alertas = new ArrayList<>();

    public Mascota(int id, String nombre, String especie, String raza, String tamano, int edad) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.tamano = tamano;
        this.edad = edad;
    }

    public void actualizarDatos(String nombre, String especie, String raza, String tamano, int edad) {
        this.nombre = nombre;
        this.especie = especie;
        this.raza = raza;
        this.tamano = tamano;
        this.edad = edad;
    }

    public void agregarNecesidadEspecial(String necesidad) {
        necesidadesEspeciales.add(necesidad);
    }

    public void agregarPreferenciaTrato(String preferencia) {
        preferenciasTrato.add(preferencia);
    }

    public void agregarAlerta(AlertaSalud alerta) {
        alertas.add(alerta);
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public String getTamano() {
        return tamano;
    }
}
