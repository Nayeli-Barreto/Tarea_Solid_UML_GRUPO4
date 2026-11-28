package com.petdaycare.centro;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class HistorialAtencion {

    private int id;
    private Date fecha = new Date();
    private List<String> observaciones = new ArrayList<>();
    private List<String> comentarios = new ArrayList<>();

    public HistorialAtencion(int id) {
        this.id = id;
    }

    public void agregarComentario(String comentario) {
        comentarios.add(comentario);
    }

    public void actualizarObservaciones(String observacion) {
        observaciones.add(observacion);
    }

    public List<String> consultarHistorial() {
        List<String> todo = new ArrayList<>(observaciones);
        todo.addAll(comentarios);
        return todo;
    }
}
