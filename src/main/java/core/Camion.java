package core;

public class Camion extends Vehicule {
    private static final double TARIF = 5600;
    public Camion(String immatriculation) {
        super(immatriculation); 
    }
    
    @Override
    public double CalculerTarif() {
        return this.TARIF;
    }
}