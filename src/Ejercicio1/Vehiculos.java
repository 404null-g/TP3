package Ejercicio1;

abstract class Vehiculo {
    protected String marca, modelo;
    protected double tarifaBase;

    public Vehiculo(String marca, String modelo, double tarifaBase) {
        this.marca = marca;
        this.modelo = modelo;
        this.tarifaBase = tarifaBase;
    }
    public abstract void mostrarInformacion();
}

class Camioneta extends Vehiculo {
    private double capacidadCarga;

    public Camioneta(String marca, String modelo, double tarifa, double carga) {
        super(marca, modelo, tarifa);
        this.capacidadCarga = carga;
    }
    @Override
    public void mostrarInformacion() {
        System.out.println("Camioneta: " + marca + " " + modelo + " | Carga: " + capacidadCarga + "kg | Tarifa: $" + tarifaBase);
    }
}

class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta(String marca, String modelo, double tarifa, int cilindrada) {
        super(marca, modelo, tarifa);
        this.cilindrada = cilindrada;
    }
    @Override
    public void mostrarInformacion() {
        System.out.println("Moto: " + marca + " " + modelo + " | Cilindrada: " + cilindrada + "cc | Tarifa: $" + tarifaBase);
    }
}
