package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.Contrat;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IContratRepository extends JpaRepository<Contrat, Long> {

    Optional<Contrat> findByReservation_IdReservation(Long idReservation);

    List<Contrat> findByValide(boolean valide);

    List<Contrat> findByReservation_Client_NomIgnoreCaseAndReservation_Client_PrenomIgnoreCase(String nom, String prenom);

    @Query("""
        SELECT c FROM Contrat c
        WHERE c.reservation.dateFin BETWEEN :dateDebut AND :dateLimite
          AND c.reservation.statut = tn.esprit.autoloc.domain.StatutReservation.CONFIRMEE
    """)
    List<Contrat> findContratsArrivantAEcheance(@Param("dateDebut") LocalDate dateDebut,
                                                @Param("dateLimite") LocalDate dateLimite);
}