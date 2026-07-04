package core;

public class Bus extends Vehicule {
    private static final double TARIF = 2800.0;
    private static final int TEMPS_SERVICE = 2500;

    public Bus(String immatriculation) {
        super(immatriculation); 
    }
    
    @Override
    public double calculerTarif() {
        return TARIF;
    }

    @Override
    public int tempsServiceMs() {
        return TEMPS_SERVICE;
    }
}