package com.petdaycare.pagos;

public class PagoTransferencia implements IMetodoPago {

    @Override
    public boolean procesarPago(double total) {
        System.out.println("[PagoTransferencia] Procesando pago de $" + total);
        return total > 0;
    }
}
