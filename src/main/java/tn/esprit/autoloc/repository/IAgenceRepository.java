package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Agence;

import java.math.BigDecimal;
import java.util.List;

public interface IAgenceRepository extends JpaRepository<Agence, Long> {

    List<Agence> findByVilleIgnoreCase(String ville);

    List<Agence> findDistinctByVehicules_Reservations_Contrat_MontantTotalGreaterThan(BigDecimal montant);

    @Query("""
        SELECT a.idAgence, a.nom, COALESCE(SUM(c.montantTotal), 0)
        FROM Agence a
        LEFT JOIN a.vehicules v
        LEFT JOIN v.reservations r
        LEFT JOIN r.contrat c
        GROUP BY a.idAgence, a.nom
    """)
    List<Object[]> getChiffreAffairesParAgence();
}
