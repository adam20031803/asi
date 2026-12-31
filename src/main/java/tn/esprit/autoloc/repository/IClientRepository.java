package tn.esprit.autoloc.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tn.esprit.autoloc.domain.Client;

import java.util.List;
import java.util.Optional;

public interface IClientRepository extends JpaRepository<Client, Long> {

    Optional<Client> findByEmail(String email);

    Optional<Client> findByNumPermis(String numPermis);

    boolean existsByEmail(String email);

    boolean existsByNumPermis(String numPermis);

    /** Recherche par nom ET prénom (insensible à la casse). */
    List<Client> findByNomIgnoreCaseAndPrenomIgnoreCase(String nom, String prenom);

    @Query("""
        SELECT c FROM Client c
        LEFT JOIN c.reservations r
        GROUP BY c
        ORDER BY COUNT(r) DESC
    """)
    List<Client> findTopClientsByReservations(Pageable pageable);
}
