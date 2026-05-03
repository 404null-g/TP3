package Ejercicio2;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Suscripcion> listaSuscripciones = new ArrayList<>();
        listaSuscripciones.add(new PlanFamiliar("gimena@mail.com", 101, 3000, 2));
        listaSuscripciones.add(new PlanPremium("alderete@mail.com", 102, 3000));

        double totalGanancias = 0;
        for (Suscripcion s : listaSuscripciones) {
            totalGanancias += s.calcularCostoMensual();
        }
        System.out.println("Ganancias totales de la empresa: $" + totalGanancias);
    }
}
