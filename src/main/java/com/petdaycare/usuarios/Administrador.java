package com.petdaycare.usuarios;

import com.petdaycare.centro.Centro;
import java.util.List;
import java.util.Map;

public class Administrador extends UsuarioSistema {

    private Centro centro;

    public Administrador(int id, String nombre, Centro centro) {
        super(id, nombre);
        this.centro = centro;
    }

    public void crearPromocion() {
        System.out.println("Promocion creada");
    }

    public void crearRestriccion() {
        System.out.println("Restriccion creada"); 
    }

    public void editarServicio() {
        System.out.println("Servicio editado"); 
    }

    public void crearPoliticaCancelacion() {
        System.out.println("Politica de cancelacion creada"); 
    }

    public Map<String, Object> consultarConfiguracion() {
        return centro.consultarConfiguracion();
    }

    public boolean guardarConfiguracion(Map<String, Object> datos) {
        List<String> errores = centro.validarConfiguracion(datos);
        if (!errores.isEmpty()) {
            return false;
        }
        return centro.guardarConfiguracion(datos);
    }

    public boolean desactivarServicio(int idServicio, boolean confirmado) {
        return centro.desactivarServicio(idServicio, confirmado);
    }
}
