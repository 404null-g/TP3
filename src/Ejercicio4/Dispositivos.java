package Ejercicio4;

interface TomarFoto { void tomarFoto(); }
interface ConectarWifi { void conectarWifi(); }

abstract class Dispositivo { String nombre; }

class Celular extends Dispositivo implements TomarFoto, ConectarWifi {
    public void tomarFoto() { System.out.println("Celular capturando imagen..."); }
    public void conectarWifi() { System.out.println("Celular conectado a la red."); }
}