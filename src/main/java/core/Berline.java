package core;

public class Berline extends Vehicule {
    private static final double TARIF = 1200;
    public Berline(String immatriculation) {
        super(immatriculation); 
    }
    
    @Override
    public double CalculerTarif() {
        return this.TARIF;
    }
}