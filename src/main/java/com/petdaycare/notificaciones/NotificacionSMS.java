package com.petdaycare.notificaciones;

import com.petdaycare.usuarios.Usuario;

public class NotificacionSMS implements INotificacion {

    @Override
    public void enviar(Usuario usuario, String mensaje) {
        System.out.println("[SMS a " + usuario.getTelefono() + "] " + mensaje);
    }
}
