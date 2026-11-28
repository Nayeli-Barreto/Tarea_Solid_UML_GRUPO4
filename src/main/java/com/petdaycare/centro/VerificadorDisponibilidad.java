package com.petdaycare.centro;

import com.petdaycare.reserva.EstadoReserva;
import com.petdaycare.reserva.Reserva;
import java.util.Date;

public class VerificadorDisponibilidad implements IVerificadorDisponibilidad {

    private int id;
    private Date fecha = new Date();
    private int cuposDisponibles;
    private int personalDisponible;
    private EstadoReserva estado = EstadoReserva.DISPONIBLE;

    public VerificadorDisponibilidad(int id, int cuposDisponibles, int personalDisponible) {
        this.id = id;
        this.cuposDisponibles = cuposDisponibles;
        this.personalDisponible = personalDisponible;
    }

    @Override
    public boolean verificar(Reserva reserva) {
        return hayCupos() && cuposDisponibles >= reserva.getMascotas().size();
    }

    public boolean hayCupos() {
        return cuposDisponibles > 0 && personalDisponible > 0;
    }

    public void actualizarCupos() {
        cuposDisponibles--;
    }
}
