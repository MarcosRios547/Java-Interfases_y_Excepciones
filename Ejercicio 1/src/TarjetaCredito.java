public class TarjetaCredito implements Pago, PagoConDescuento {

    @Override
    public double aplicarDescuento(double monto) {
        return monto * 0.90; // 10% descuento
    }

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pagando con tarjeta de credito: $" + monto);
    }
}
