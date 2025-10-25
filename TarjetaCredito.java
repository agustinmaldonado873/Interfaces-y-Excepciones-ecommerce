package tp8.ecommerce;

public class TarjetaCredito implements PagoConDescuento {

    @Override
    public void procesarPago(double monto) {
        System.out.println("Pago con tarjeta procesado: $" + monto);
    }

    @Override
    public double aplicarDescuento(double porcentaje) {
        System.out.println("Descuento aplicado del " + porcentaje + "%");
        return porcentaje;
    }
}

