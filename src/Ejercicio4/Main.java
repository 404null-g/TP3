package Ejercicio4;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Celular miS24 = new Celular();
        miS24.nombre = "Samsung S24 de Gimena";

        System.out.println("--- Probando Dispositivo: " + miS24.nombre + " ---");

        // Probamos las interfaces
        miS24.conectarWifi();
        miS24.tomarFoto();


        if (miS24 instanceof ConectarWifi) {
            System.out.println("La conexión WiFi esta activa.");
        }
    }
}