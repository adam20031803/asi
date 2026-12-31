package tn.esprit.autoloc.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.domain.CategorieVehicule;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {

    Optional<Vehicule> findByImmatriculation(String immatriculation);

    boolean existsByImmatriculation(String immatriculation);

    List<Vehicule> findByStatut(StatutVehicule statut);

    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    List<Vehicule> findByAgence_IdAgence(Long idAgence);

    @Query("""
        SELECT v FROM Vehicule v
        WHERE LOWER(v.agence.ville) = LOWER(:ville)
          AND v.categorie = :categorie
          AND v.statut = tn.esprit.autoloc.domain.StatutVehicule.DISPONIBLE
          AND v.idVehicule NOT IN (
              SELECT r.vehicule.idVehicule FROM Reservation r
              WHERE r.statut <> tn.esprit.autoloc.domain.StatutReservation.ANNULEE
                AND r.dateDebut <= :dateFin
                AND r.dateFin >= :dateDebut
          )
    """)
    List<Vehicule> findVehiculesDisponibles(@Param("ville") String ville,
                                            @Param("categorie") CategorieVehicule categorie,
                                            @Param("dateDebut") LocalDate dateDebut,
                                            @Param("dateFin") LocalDate dateFin);
}
