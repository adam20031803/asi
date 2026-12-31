package tn.esprit.autoloc.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.StatutReservation;
import tn.esprit.autoloc.domain.StatutVehicule;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.repository.IReservationRepository;
import tn.esprit.autoloc.repository.IVehiculeRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class VehiculeSchedulerService {

    private final IReservationRepository reservationRepository;
    private final IVehiculeRepository vehiculeRepository;

    /**
     * Chaque jour à 1h du matin, clôture les réservations arrivées à terme
     * et remet les véhicules associés au statut DISPONIBLE.
     */
    @Scheduled(cron = "0 0 1 * * *")
    @Transactional
    public void libererVehiculesFinLocation() {
        LocalDate aujourdHui = LocalDate.now();
        List<Reservation> reservationsExpirees = reservationRepository
                .findByStatutAndDateFinLessThanEqual(StatutReservation.CONFIRMEE, aujourdHui);

        for (Reservation reservation : reservationsExpirees) {
            reservation.setStatut(StatutReservation.TERMINEE);
            reservationRepository.save(reservation);

            Vehicule vehicule = reservation.getVehicule();
            if (vehicule != null && vehicule.getStatut() != StatutVehicule.DISPONIBLE) {
                vehicule.setStatut(StatutVehicule.DISPONIBLE);
                vehiculeRepository.save(vehicule);
            }
        }

        log.info("VehiculeSchedulerService: {} réservation(s) clôturée(s) et véhicule(s) remis à DISPONIBLE.",
                reservationsExpirees.size());
    }
}
