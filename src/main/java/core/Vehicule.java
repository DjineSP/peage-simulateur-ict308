package core;

import java.io.Serializable;

public abstract class Vehicule implements Serializable {
    
    private String immatriculation;
    
    public Vehicule(String immatriculation) {
        this.immatriculation = immatriculation;
    }
    
    // Getters
    public String getImmatriculation() { return immatriculation; }
    
    // Méthode abstraite
    public abstract double CalculerTarif();

    @Override
    public String toString() {
        return "Vehicule{" +
                "immatriculation='" + immatriculation + '\'' +
                '}';
    }
}