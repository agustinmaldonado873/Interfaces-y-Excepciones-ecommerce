package tp8.ecommerce;

public class Main {
    public static void main(String[] args) {
        Cliente c1 = new Cliente("Agustin");
        Pedido pedido = new Pedido(c1);

        pedido.agregarProducto(new Producto("Teclado", 20000));
        pedido.agregarProducto(new Producto("Mouse", 10000));

        double total = pedido.calcularTotal();
        System.out.println("Total del pedido: $" + total);

        pedido.cambiarEstado("En preparacion");

        // Probar dos formas de pago
        Pago pago1 = new PayPal();
        pago1.procesarPago(total);

        PagoConDescuento pago2 = new TarjetaCredito();
        double desc = pago2.aplicarDescuento(10);        // 10%
        double totalConDesc = total * (1 - desc/100.0);
        pago2.procesarPago(totalConDesc);
    }
}
