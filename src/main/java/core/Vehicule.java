package core;

import java.io.Serializable;

public abstract class Vehicule implements Serializable {
    
    protected final String immatriculation;
    protected final long dateArrivee;

    public Vehicule(String immatriculation) {
        this.immatriculation = immatriculation;
        this.dateArrivee = System.currentTimeMillis();
    }
    
    // Getters
    public String getImmatriculation() { return immatriculation; }
    public long getDateArrivee() { return dateArrivee; }

    // Chaque type de véhicule calcule son propre tarif (Polymorphisme)
    public abstract double calculerTarif();

    // Chaque type de véhicule définit son propre temps de service (Polymorphisme)
    public abstract int tempsServiceMs();

    @Override
    public String toString() {
        return String.format("%s[%d]", getClass().getSimpleName(), this.immatriculation.hashCode());
    }
}