package tn.esprit.autoloc.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.repository.IContratRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContratSchedulerService {

    private final IContratRepository contratRepository;

    /**
     * Tous les jours de la semaine (lundi à vendredi) à 7h du matin,
     * identifie les contrats arrivant à échéance sous 48 heures.
     */
    @Scheduled(cron = "0 0 7 * * MON-FRI")
    @Transactional(readOnly = true)
    public void identifierContratsArrivantAEcheance() {
        LocalDate aujourdHui = LocalDate.now();
        LocalDate dateLimite = aujourdHui.plusDays(2);
        List<Contrat> contrats = contratRepository.findContratsArrivantAEcheance(aujourdHui, dateLimite);

        log.info("ContratSchedulerService: {} contrat(s) arrivant à échéance sous 48h (entre {} et {}).",
                contrats.size(), aujourdHui, dateLimite);
        for (Contrat contrat : contrats) {
            log.info("Contrat #{} (échéance: {})",
                    contrat.getIdContrat(),
                    contrat.getReservation() != null ? contrat.getReservation().getDateFin() : "N/A");
        }
    }
}
