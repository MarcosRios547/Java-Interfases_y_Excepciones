public class Prueba {
    public static void main(String[] args) {

        Cliente cliente = new Cliente("Juan Perez");

        Pedido pedido = new Pedido(cliente);
        pedido.agregarProducto(new Producto("Mouse", 2500));
        pedido.agregarProducto(new Producto("Teclado", 8000));

        System.out.println("Total del pedido: $" + pedido.calcularTotal());

        pedido.cambiarEstado("Listo para enviar");

        TarjetaCredito tarjeta = new TarjetaCredito();

        double totalConDescuento = tarjeta.aplicarDescuento(pedido.calcularTotal());

        tarjeta.procesarPago(totalConDescuento);
    }
}
