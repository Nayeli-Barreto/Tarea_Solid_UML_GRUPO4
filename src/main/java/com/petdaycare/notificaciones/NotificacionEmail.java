package com.petdaycare.notificaciones;

import com.petdaycare.usuarios.Usuario;

public class NotificacionEmail implements INotificacion {

    @Override
    public void enviar(Usuario usuario, String mensaje) {
        System.out.println("[EMAIL a " + usuario.getCorreo() + "] " + mensaje);
    }
}
