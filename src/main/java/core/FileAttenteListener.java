package core;

public interface FileAttenteListener {
    void onFileChanged(int tailleFile, double soldeCaisse);
    void onVehiculeTraite(Vehicule v, int idGuichet);
}
