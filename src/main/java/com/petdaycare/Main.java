package com.petdaycare;

import com.petdaycare.centro.Centro;
import com.petdaycare.centro.Incidente;
import com.petdaycare.centro.PoliticaCancelacion;
import com.petdaycare.centro.VerificadorDisponibilidad;
import com.petdaycare.mascota.Mascota;
import com.petdaycare.notificaciones.NotificacionEmail;
import com.petdaycare.pagos.PagoTarjeta;
import com.petdaycare.reserva.Reserva;
import com.petdaycare.servicios.Guarderia;
import com.petdaycare.servicios.IServicio;
import com.petdaycare.servicios.Paseo;
import com.petdaycare.usuarios.Administrador;
import com.petdaycare.usuarios.Usuario;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) {
        System.out.println("=== PRUEBA PETDAYCARE ===");

        VerificadorDisponibilidad verificador = new VerificadorDisponibilidad(1, 5, 2);
        PoliticaCancelacion politica = new PoliticaCancelacion(1, 24, 50.0, "Reembolso parcial");
        Centro centro = new Centro(1, "PetDayCare Guayaquil", "Av. Principal", 20, verificador, politica);
        Administrador admin = new Administrador(1, "Admin", centro);

        Usuario ana = new Usuario(1, "Ana Perez", "ana@email.com", "0991234567");
        Mascota firulais = ana.registrarMascota(new Mascota(1, "Firulais", "Perro", "Mestizo", "Mediano", 3));
        System.out.println("Mascota registrada: " + firulais.getNombre());

        List<IServicio> servicios = Arrays.asList(new Guarderia(15.0), new Paseo(10.0));
        Reserva reserva = ana.crearReserva(centro, Arrays.asList(firulais), servicios,
                new PagoTarjeta(), new NotificacionEmail());
        System.out.println("Estado tras bloquear cupo: " + reserva.getEstadoReserva());
        System.out.println(reserva.obtenerResumen());
        reserva.confirmar();
        System.out.println("Estado tras pagar: " + reserva.getEstadoReserva());

        Incidente incidente = ana.reportarIncidente(centro, reserva, "Problema con el trato");
        incidente.registrarSolucion("Se contacto al cliente");
        incidente.resolver();
        System.out.println(incidente.consultarDetalle());

        Map<String, Object> datos = new HashMap<>();
        datos.put("precio", 20.0);
        datos.put("capacidad", 10);
        System.out.println("Configuracion guardada: " + admin.guardarConfiguracion(datos));

        System.out.println("=== FIN ===");
    }
}
