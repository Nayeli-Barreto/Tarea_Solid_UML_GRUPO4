package com.petdaycare.centro;

import com.petdaycare.reserva.EstadoReserva;
import com.petdaycare.reserva.Reserva;
import com.petdaycare.servicios.IServicio;
import com.petdaycare.usuarios.Cuidador;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Centro {

    private int id;
    private String nombre;
    private String direccion;
    private int capacidad;
    private String horario;
    private List<IServicio> servicios = new ArrayList<>();
    private List<Cuidador> cuidadores = new ArrayList<>();
    private List<Restriccion> restricciones = new ArrayList<>();
    private Map<String, Object> configuracion = new HashMap<>();
    private IVerificadorDisponibilidad verificador;
    private PoliticaCancelacion politicaCancelacion;

    public Centro(int id, String nombre, String direccion, int capacidad, IVerificadorDisponibilidad verificador, PoliticaCancelacion politicaCancelacion) {
        this.id = id;
        this.nombre = nombre;
        this.direccion = direccion;
        this.capacidad = capacidad;
        this.verificador = verificador;
        this.politicaCancelacion = politicaCancelacion;
    }

    public void agregarServicio(IServicio servicio) {
        servicios.add(servicio);
    }

    public void eliminarServicio(IServicio servicio) {
        servicios.remove(servicio);
    }

    public void agregarCuidador(Cuidador cuidador) {
        cuidadores.add(cuidador);
    }

    public boolean verificarDisponibilidad(Reserva reserva) {
        return verificador.verificar(reserva);
    }

    public void actualizarHorario(String horario) {
        this.horario = horario;
    }

    public boolean validarRestricciones(Reserva reserva) {
        for (Restriccion r : restricciones) {
            if (!r.validar()) {
                return false;
            }
        }
        return true;
    }

    public boolean bloquearCupo(Reserva reserva) {
        reserva.setEstadoReserva(EstadoReserva.EN_ESPERA); 
        return true;
    }

    public void ocuparCupo(Reserva reserva) {
        System.out.println("Cupo ocupado para la reserva " + reserva.getId()); 
    }

    public void liberarCupo(Reserva reserva) {
        System.out.println("Cupo liberado de la reserva " + reserva.getId()); 
    }

    public void asignarPersonal(Incidente incidente) {
        System.out.println("Incidente asignado al personal del centro"); 
    }

    public Map<String, Object> consultarConfiguracion() {
        return configuracion;
    }

    public List<String> validarConfiguracion(Map<String, Object> datos) {
        List<String> errores = new ArrayList<>();
        Object precio = datos.get("precio");
        if (precio instanceof Number && ((Number) precio).doubleValue() < 0) {
            errores.add("El precio no puede ser negativo");
        }
        Object cap = datos.get("capacidad");
        if (cap instanceof Number && ((Number) cap).intValue() <= 0) {
            errores.add("La capacidad debe ser mayor a cero");
        }
        return errores;
    }

    public boolean guardarConfiguracion(Map<String, Object> datos) {
        configuracion.putAll(datos);
        return true;
    }

    public boolean desactivarServicio(int idServicio, boolean confirmado) {
        if (tieneReservasFuturas(idServicio) && !confirmado) {
            return false; 
        }
        return true; 
    }

    public boolean tieneReservasFuturas(int idServicio) {
        return false; 
    }
}
