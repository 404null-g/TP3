package Ejercicio3;

public class Main {
    public static void main(String[] args) {
        //  diferentes métodos de pago
        MetodoPago tarjeta = new TarjetaCredito();
        MetodoPago cripto = new Criptomoneda();

        System.out.println("--- Procesando Carrito de Compras ---");

        // El motor de carrito no necesita saber qué método
        tarjeta.procesarPago(15500.50);
        cripto.procesarPago(2500.00);

        System.out.println("Pago finalizado con éxito.");
    }
}