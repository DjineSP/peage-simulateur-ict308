package persistence;

import java.util.List;
import java.util.Optional;

public interface EtatPeageDAO {

    void sauvegarder(EtatPeage etat);

    List<EtatPeage> listerTout();

    Optional<EtatPeage> dernierPourAxe(String axe);
}
