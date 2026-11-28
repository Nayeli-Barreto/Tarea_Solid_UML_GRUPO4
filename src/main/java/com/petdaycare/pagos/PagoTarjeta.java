package com.petdaycare.pagos;

public class PagoTarjeta implements IMetodoPago {

    @Override
    public boolean procesarPago(double total) {
        System.out.println("[PagoTarjeta] Procesando pago de $" + total);
        return total > 0;
    }
}
