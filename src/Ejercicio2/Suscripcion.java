package Ejercicio2;

abstract class Suscripcion {
    protected String email;
    protected int idCliente;
    protected double costoBase;

    public Suscripcion(String email, int id, double costo) {
        this.email = email;
        this.idCliente = id;
        this.costoBase = costo;
    }
    public abstract double calcularCostoMensual();
}

class PlanFamiliar extends Suscripcion {
    private int perfilesExtra;
    public PlanFamiliar(String email, int id, double costo, int perfiles) {
        super(email, id, costo);
        this.perfilesExtra = perfiles;
    }
    @Override
    public double calcularCostoMensual() { return costoBase + (perfilesExtra * 500); }
}

class PlanPremium extends Suscripcion {
    public PlanPremium(String email, int id, double costo) { super(email, id, costo); }
    @Override
    public double calcularCostoMensual() { return costoBase + 1500; }
}
