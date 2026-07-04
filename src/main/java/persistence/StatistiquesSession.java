package persistence;

// StatistiquesSession est un record Java qui encapsule les statistiques d'une session de péage.
public record StatistiquesSession(long total, double solde, double attenteMoyenneSecondes) {
}
