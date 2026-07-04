package persistence;

import java.time.LocalDateTime;

// PassageEnregistre est un record Java qui encapsule les informations d'un passage de véhicule enregistré dans la base de données.
public record PassageEnregistre(String immatriculation, String typeVehicule,
                                double montant, int idGuichet,
                                LocalDateTime dateArrivee, LocalDateTime datePassage) {
}
