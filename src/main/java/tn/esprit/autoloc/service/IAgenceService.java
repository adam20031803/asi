package tn.esprit.autoloc.service;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.web.dto.ChiffreAffairesAgenceDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IAgenceService {

    Agence createAgence(Agence agence);

    Agence updateAgence(Long id, Agence agence);

    Agence getAgenceById(Long id);

    List<Agence> getAllAgences();

    void deleteAgence(Long id);

    List<Agence> getAgencesByVille(String ville);

    List<Agence> getAgencesWithContratMontantSuperieurA(BigDecimal montant);

    List<ChiffreAffairesAgenceDTO> getChiffreAffairesParAgence();
}
