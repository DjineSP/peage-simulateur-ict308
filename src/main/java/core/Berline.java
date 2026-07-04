package core;

public class Berline extends Vehicule {
    private static final double TARIF = 1200.0;
    private static final int TEMPS_SERVICE = 1500;
    
    public Berline(String immatriculation) {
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