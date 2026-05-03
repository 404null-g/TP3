package Ejercicio5;

public class Main {
    public static void main(String[] args) {

        // Creamos los personajes

        Naruto narutoUzunaki = new Naruto();

        Sasuke sasukeUchiha = new Sasuke();

        System.out.println("--- Inicio del Combate Ninja ---");
        System.out.println("Vida de Naruto: " + narutoUzunaki.puntosVida);
        System.out.println("Vida de Sasuke: " + sasukeUchiha.puntosVida);
        System.out.println("---------------------------------");

        // Ejecucion de los poderes

        narutoUzunaki.usarPoderMaximo(); // ¡Naruto prepara su RASENGAN!
        sasukeUchiha.usarPoderMaximo(); // ¡Sasuke activa su SHARINGAN!

        System.out.println("---------------------------------");

        // Simulación de combate
        System.out.println("Sasuke lanza un Kunai y acierta.");
        System.out.println("Naruto recibe un golpe de 20.");
        narutoUzunaki.recibirDanio(20);
        System.out.println("Vida restante de Naruto: " + narutoUzunaki.puntosVida);

        System.out.println("Naruto contraataca con un golpe físico de 20.");
        System.out.println("Sasuke esquiva parte del daño con su Sharingan.");
        sasukeUchiha.recibirDanio(20);
        System.out.println("Vida restante de Sasuke: " + sasukeUchiha.puntosVida);

        System.out.println("--- Fin de la Simulación ---");
    }
}