package tn.esprit.chaymagjimacce11.web.dto;

import tn.esprit.chaymagjimacce11.domain.CategorieVehicule;
import tn.esprit.chaymagjimacce11.domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public record VehiculeResponseDTO(
        Long id,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        String agenceNom,
        List<String> equipements
) { }
