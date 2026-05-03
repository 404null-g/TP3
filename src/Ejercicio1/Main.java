package Ejercicio1;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vehiculo> flota = new ArrayList<>();
        flota.add(new Camioneta("Ford", "Transit", 5000, 1200));
        flota.add(new Motocicleta("Honda", "CB500", 2500, 500));

        System.out.println("--- Reporte Detallado de Flota ---");
        for (Vehiculo v : flota) {
            v.mostrarInformacion();
        }
    }
}