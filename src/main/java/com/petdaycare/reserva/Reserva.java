package com.petdaycare.reserva;

import com.petdaycare.centro.Centro;
import com.petdaycare.mascota.Mascota;
import com.petdaycare.notificaciones.INotificacion;
import com.petdaycare.pagos.IMetodoPago;
import com.petdaycare.servicios.IServicio;
import com.petdaycare.usuarios.Usuario;
import java.util.Date;
import java.util.List;

public class Reserva {

    private String id;
    private Date fechaInicio = new Date();
    private Date fechaFin = new Date();
    private EstadoReserva estadoReserva = EstadoReserva.DISPONIBLE;
    private INotificacion notificador;   
    private IMetodoPago metodoPago;   
    private boolean esRecurrente;
    private FrecuenciaReserva frecuencia;
    private Usuario usuario;
    private Centro centro;
    private List<Mascota> mascotas;
    private List<IServicio> servicios;

    public Reserva(String id, Usuario usuario, Centro centro, List<Mascota> mascotas,
                   List<IServicio> servicios, IMetodoPago metodoPago, INotificacion notificador) {
        this.id = id;
        this.usuario = usuario;
        this.centro = centro;
        this.mascotas = mascotas;
        this.servicios = servicios;
        this.metodoPago = metodoPago;
        this.notificador = notificador;
    }

    public boolean confirmar() {
        if (estadoReserva != EstadoReserva.EN_ESPERA) {
            return false;
        }
        boolean aprobado = metodoPago.procesarPago(calcularMonto());
        if (!aprobado) {
            return false; 
        }
        centro.ocuparCupo(this);
        estadoReserva = EstadoReserva.CONFIRMADO;
        notificador.enviar(usuario, "Reserva " + id + " confirmada");
        return true;
    }

    public void cancelar() {
        if (estadoReserva == EstadoReserva.CONFIRMADO) {
            return; 
        }
        estadoReserva = EstadoReserva.CANCELADO;
        centro.liberarCupo(this);
    }

    public double calcularMonto() {
        double total = 0;
        for (IServicio s : servicios) {
            total += s.calcularPrecio();
        }
        return total * mascotas.size();
    }

    public void programarRecurrencia(FrecuenciaReserva frecuencia) {
        this.esRecurrente = true;
        this.frecuencia = frecuencia;
    }

    public String obtenerResumen() {
        return "Reserva " + id + ": " + mascotas.size() + " mascota(s), total $" + calcularMonto();
    }

    public boolean modificarSeleccion(List<IServicio> nuevosServicios) {
        this.servicios = nuevosServicios;
        return true;
    }

    public String getId() {
        return id;
    }

    public List<Mascota> getMascotas() {
        return mascotas;
    }

    public EstadoReserva getEstadoReserva() {
        return estadoReserva;
    }

    public void setEstadoReserva(EstadoReserva estadoReserva) {
        this.estadoReserva = estadoReserva;
    }
}
