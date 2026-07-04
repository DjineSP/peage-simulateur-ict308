package core;

public class Camion extends Vehicule {
    private static final double TARIF = 5600.0;
    private static final int TEMPS_SERVICE = 4000;

    public Camion(String immatriculation) {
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