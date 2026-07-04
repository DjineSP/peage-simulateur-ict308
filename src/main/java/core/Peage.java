package core;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


public class Peage {
    private final LinkedList<Vehicule> file = new LinkedList<>();
    private final String axe;
    private double soldeCaisse;
    private long totalVehiculesTraites;
    
    private long sommeAttenteMs; // moyenneAttente = sommeAttenteMs / totalVehiculesTraites

    private int capaciteMax = Integer.MAX_VALUE; // Capacite max de la file (modifiable par l'IHM, sinon illimitee)

    private List<FileAttenteListener> listeners = new ArrayList<>();

    public Peage() {
        this.axe = "Axe Yaoundé-Douala";
        this.soldeCaisse = 0.0;
        this.totalVehiculesTraites = 0;
        this.sommeAttenteMs = 0;
    }

    // Charge l'etat du peage depuis la base de donnees (au demarrage de l'application)
    public synchronized void charger(double solde, long total, double attenteMoyenneSecondes) {
        this.soldeCaisse = solde;
        this.totalVehiculesTraites = total;
        this.sommeAttenteMs = Math.round(attenteMoyenneSecondes * 1000.0 * total);
    }

    // Modifie la capacite max de la file (appelé par l'IHM)
    public synchronized void setCapaciteMax(int capaciteMax) {
        this.capaciteMax = capaciteMax;
        this.notifyAll();
    }

    // Retourne la capacite max de la file (appelé par l'IHM)
    public synchronized int getCapaciteMax() {
        return this.capaciteMax;
    }

    // Ajout d'un véhicule (appelé par le générateur de trafic)
    public synchronized void ajouterVehicule(Vehicule v) throws InterruptedException {
        while (this.file.size() >= this.capaciteMax) {
            wait();
        }
        file.addLast(v);
        System.out.printf("[%s] Arrivee: %s (File: %d / %d)%n",
            this.axe, v.getImmatriculation(), this.file.size(), this.capaciteMax);
        this.notifyAll();
    }

    // Retrait d'un véhicule (appelé par un guichet de péage)
    public synchronized Vehicule retirerVehicule() throws InterruptedException {
        while (this.file .isEmpty()) {
            wait();
        }
        Vehicule v = this.file.removeFirst();
        // Une place s'est liberee : reveille un producteur eventuellement bloque.
        this.notifyAll();
        return v;
    }

    // Encaissement avec synchronisation
    public synchronized void encaisser(Vehicule v) {
        if (v == null) return;
        double montant = v.calculerTarif();
        this.soldeCaisse += montant;
        
        this.totalVehiculesTraites++;
        
        this.sommeAttenteMs += System.currentTimeMillis() - v.getDateArrivee();
        System.out.printf("[%s] Encaissement: %.0f FCFA (Total: %.0f FCFA)%n",
            this.axe, montant, this.soldeCaisse);
    }
    
    // Reinitialise l'etat du peage (appelé par l'IHM lors d'un reset)
    public synchronized void reinitialiser() {
        this.file.clear();
        this.soldeCaisse = 0.0;
        this.totalVehiculesTraites = 0;
        this.sommeAttenteMs = 0;
        this.notifyAll();
    }

    // Temps d'attente moyen (en secondes) sur tous les vehicules encaisses.
    public synchronized double getAttenteMoyenneSecondes() {
        if (this.totalVehiculesTraites == 0) return 0.0;
        return (this.sommeAttenteMs / 1000.0) / this.totalVehiculesTraites;
    }

    // Getters synchronisés
    public synchronized int getTailleFile() {
        return this.file .size();
    }

    public synchronized double getSoldeCaisse() {
        return this.soldeCaisse;
    }
    
    public synchronized long getTotalVehiculesTraites() {
        return this.totalVehiculesTraites;
    }
    
    public String getAxe() {
        return this.axe;
    }

    public void addListener(FileAttenteListener l) {
        this.listeners.add(l);
    }

    public void notifierFileChangee() {
        for (FileAttenteListener l : this.listeners) {
            l.onFileChanged(getTailleFile(), getSoldeCaisse());
        }
    }

    public void notifierVehiculeTraite(Vehicule v, int idGuichet) {
        for (FileAttenteListener l : this.listeners) {
            l.onVehiculeTraite(v, idGuichet);
        }
    }
}