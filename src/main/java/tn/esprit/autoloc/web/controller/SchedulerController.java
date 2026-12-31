package tn.esprit.autoloc.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autoloc.service.impl.ContratSchedulerService;
import tn.esprit.autoloc.service.impl.VehiculeSchedulerService;

import java.time.LocalDateTime;

/**
 * Contrôleur utilitaire permettant de déclencher manuellement les tâches planifiées (TP3)
 * depuis Swagger UI ou Postman sans attendre les horaires cron.
 */
@Tag(name = "Schedulers", description = "Déclenchement manuel des services planifiés (TP3)")
@RestController
@RequestMapping("/schedulers")
@RequiredArgsConstructor
public class SchedulerController {

    private final ContratSchedulerService contratSchedulerService;
    private final VehiculeSchedulerService vehiculeSchedulerService;

    public record SchedulerExecutionResponse(
            String service,
            String cron,
            String message,
            LocalDateTime executeLe) {
    }

    @Operation(summary = "Tester ContratSchedulerService (contrats à échéance sous 48h)",
               description = "Exécute manuellement la tâche planifiée normalement à 7h00 du lundi au vendredi (0 0 7 * * MON-FRI).")
    @ApiResponse(responseCode = "200", description = "Tâche exécutée (voir la console IntelliJ pour les logs détaillés)")
    @PostMapping("/contrats-echeance")
    public SchedulerExecutionResponse triggerContratScheduler() {
        contratSchedulerService.identifierContratsArrivantAEcheance();
        return new SchedulerExecutionResponse(
                "ContratSchedulerService",
                "0 0 7 * * MON-FRI",
                "Identification des contrats arrivant à échéance sous 48h exécutée (consultez les logs console).",
                LocalDateTime.now());
    }

    @Operation(summary = "Tester VehiculeSchedulerService (clôture des réservations et remise à DISPONIBLE)",
               description = "Exécute manuellement la tâche planifiée normalement tous les jours à 1h00 du matin (0 0 1 * * *).")
    @ApiResponse(responseCode = "200", description = "Tâche exécutée (voir la console IntelliJ pour les logs détaillés)")
    @PostMapping("/liberer-vehicules")
    public SchedulerExecutionResponse triggerVehiculeScheduler() {
        vehiculeSchedulerService.libererVehiculesFinLocation();
        return new SchedulerExecutionResponse(
                "VehiculeSchedulerService",
                "0 0 1 * * *",
                "Clôture des réservations expirées (TERMINEE) et remise des véhicules à DISPONIBLE exécutées (consultez les logs console).",
                LocalDateTime.now());
    }
}
