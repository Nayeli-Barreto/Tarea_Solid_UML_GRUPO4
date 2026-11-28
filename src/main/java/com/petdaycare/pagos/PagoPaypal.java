package com.petdaycare.pagos;

public class PagoPaypal implements IMetodoPago {

    @Override
    public boolean procesarPago(double total) {
        System.out.println("[PagoPaypal] Procesando pago de $" + total);
        return total > 0;
    }
}
