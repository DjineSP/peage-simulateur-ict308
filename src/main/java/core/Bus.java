package core;

public class Bus extends Vehicule {
    private static final double TARIF = 2800;
    public Bus(String immatriculation) {
        super(immatriculation); 
    }
    
    @Override
    public double CalculerTarif() {
        return this.TARIF;
    }
}