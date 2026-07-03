package persistence;

import java.time.LocalDateTime;

public record EtatPeage(Long id, String axe, double soldeCaisse, long totalVehiculesTraites,
                         LocalDateTime dateSauvegarde) {

    public EtatPeage(String axe, double soldeCaisse, long totalVehiculesTraites, LocalDateTime dateSauvegarde) {
        this(null, axe, soldeCaisse, totalVehiculesTraites, dateSauvegarde);
    }
}
