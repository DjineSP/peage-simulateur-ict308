package core;

import java.util.LinkedList;
import java.util.Queue;

public class Peage {
    private Queue<Vehicule> fileAttente;
    private double SoldeCaisse;
    private String axe;
    private long totalVehiculesTraites; // Nouveau : statistiques
    
    public Peage(String axe) {
        this.axe = axe;
        this.fileAttente = new LinkedList<>();
        this.SoldeCaisse = 0.0;
        this.totalVehiculesTraites = 0;
    }
    
    // Ajout d'un véhicule (appelé par le générateur)
    public synchronized void ajouterVehicule(Vehicule v) {
        if (v == null) return;
        this.fileAttente.offer(v);
        System.out.printf("[%s]  Arrivée: %s (File: %d)%n", 
            this.axe, v, this.fileAttente.size());
        this.notifyAll();
    }
    
    // Retrait d'un véhicule (appelé par les guichets)
    public synchronized Vehicule retirerVehicule() throws InterruptedException {
        while (this.fileAttente.isEmpty()) {
            System.out.printf("[%s]  %s attend...%n", 
                this.axe, Thread.currentThread().getName());
            this.wait();
        }
        Vehicule v = this.fileAttente.poll();
        this.totalVehiculesTraites++;
        System.out.printf("[%s]  %s pris par %s%n", 
            this.axe, v.getImmatriculation(), Thread.currentThread().getName());
        return v;
    }
    
    // Encaissement avec synchronisation
    public synchronized void encaisser(Vehicule v) {
        if (v == null) return;
        double montant = v.CalculerTarif();
        this.SoldeCaisse += montant;
        System.out.printf("[%s] Encaissement: %.0f FCFA (Total: %.0f FCFA)%n", 
            this.axe, montant, this.SoldeCaisse);
    }
    
    // Getters synchronisés
    public synchronized double getSoldeCaisse() {
        return this.SoldeCaisse;
    }
    
    public synchronized int getTailleFile() {
        return this.fileAttente.size();
    }
    
    public synchronized long getTotalVehiculesTraites() {
        return this.totalVehiculesTraites;
    }
    
    public String getAxe() {
        return this.axe;
    }
}