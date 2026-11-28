package com.petdaycare.usuarios;

import com.petdaycare.centro.Centro;
import com.petdaycare.centro.Incidente;
import com.petdaycare.mascota.Mascota;
import com.petdaycare.notificaciones.INotificacion;
import com.petdaycare.pagos.IMetodoPago;
import com.petdaycare.reserva.Reserva;
import com.petdaycare.servicios.IServicio;
import java.util.ArrayList;
import java.util.List;

public class Usuario extends UsuarioSistema {

    private String correo;
    private String telefono;
    private List<Mascota> mascotas = new ArrayList<>();
    private List<Reserva> reservas = new ArrayList<>();

    public Usuario(int id, String nombre, String correo, String telefono) {
        super(id, nombre);
        this.correo = correo;
        this.telefono = telefono;
    }

    // Secuencia "Registrar Mascota"
    public Mascota registrarMascota(Mascota datos) {
        List<String> errores = validarDatosMascota(datos);
        if (!errores.isEmpty()) {
            return null;
        }
        Mascota existente = buscarMascotaRegistrada(datos);
        if (existente != null) {
            return existente;
        }
        vincularMascota(datos);
        return datos;
    }

    public List<String> validarDatosMascota(Mascota datos) {
        List<String> errores = new ArrayList<>();
        if (datos == null || datos.getNombre() == null || datos.getNombre().isEmpty()) {
            errores.add("Falta el nombre de la mascota");
        }
        return errores;
    }

    public Mascota buscarMascotaRegistrada(Mascota datos) {
        for (Mascota m : mascotas) {
            if (m.getNombre().equalsIgnoreCase(datos.getNombre())) {
                return m;
            }
        }
        return null;
    }

    public void vincularMascota(Mascota mascota) {
        mascotas.add(mascota);
    }

    // Secuencia "Reservar Servicio"
    public Reserva crearReserva(Centro centro, List<Mascota> mascotasReserva, List<IServicio> servicios,
                                IMetodoPago metodoPago, INotificacion notificador) {
        Reserva reserva = new Reserva("RES-" + (reservas.size() + 1), this, centro,
                mascotasReserva, servicios, metodoPago, notificador);
        if (!centro.validarRestricciones(reserva)) {
            return null;
        }
        if (!centro.verificarDisponibilidad(reserva)) {
            return null;
        }
        if (!centro.bloquearCupo(reserva)) {
            return null;
        }
        reservas.add(reserva);
        return reserva;
    }

    public void cancelarReserva(Reserva reserva) {
        reserva.cancelar();
    }

    // Secuencia "Atender Reporte / Incidente"
    public Incidente reportarIncidente(Centro centro, Reserva reserva, String descripcion) {
        Incidente incidente = new Incidente(1, reserva, descripcion);
        incidente.reportar();
        centro.asignarPersonal(incidente);
        return incidente;
    }

    public List<Reserva> consultarReservas() {
        return reservas;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }
}
