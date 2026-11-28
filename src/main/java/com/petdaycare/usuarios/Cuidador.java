package com.petdaycare.usuarios;

public class Cuidador extends UsuarioSistema {

    private String especialidad;

    public Cuidador(int id, String nombre, String especialidad) {
        super(id, nombre);
        this.especialidad = especialidad;
    }

    public void atenderMascota() {
        System.out.println("El cuidador " + nombre + " atiende a la mascota");
    }

    public String generarComentario() {
        return "Comentario del cuidador " + nombre;
    }
}
