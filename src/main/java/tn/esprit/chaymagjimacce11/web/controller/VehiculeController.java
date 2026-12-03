package tn.esprit.chaymagjimacce11.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.chaymagjimacce11.domain.CategorieVehicule;
import tn.esprit.chaymagjimacce11.domain.StatutVehicule;
import tn.esprit.chaymagjimacce11.service.IVehiculeService;
import tn.esprit.chaymagjimacce11.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.chaymagjimacce11.web.dto.VehiculeRequestDTO;
import tn.esprit.chaymagjimacce11.web.dto.VehiculeResponseDTO;
import tn.esprit.chaymagjimacce11.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
@RequiredArgsConstructor
@Tag(name = "Véhicules", description = "Gestion du parc de véhicules (DTO, validation, Keywords et jointures JPQL)")
public class VehiculeController {

    private final IVehiculeService vehiculeService;

    @GetMapping
    @Operation(summary = "Lister tous les véhicules (format résumé)")
    @ApiResponse(responseCode = "200", description = "Liste des véhicules récupérée avec succès")
    public List<VehiculeResumeDTO> findAll() {
        return vehiculeService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un véhicule détaillé par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule trouvé"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public VehiculeResponseDTO findById(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        return vehiculeService.findById(id);
    }

    @PostMapping
    @Operation(summary = "Créer un nouveau véhicule (validé par Bean Validation)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Véhicule créé avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou immatriculation déjà utilisée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    public ResponseEntity<VehiculeResponseDTO> create(@Valid @RequestBody VehiculeRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vehiculeService.create(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier un véhicule existant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule mis à jour avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou immatriculation déjà utilisée"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou agence introuvable")
    })
    public VehiculeResponseDTO update(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id,
            @Valid @RequestBody VehiculeRequestDTO dto
    ) {
        return vehiculeService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Supprimer un véhicule par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Véhicule supprimé avec succès"),
            @ApiResponse(responseCode = "404", description = "Véhicule introuvable")
    })
    public ResponseEntity<Void> deleteById(@Parameter(description = "Identifiant du véhicule") @PathVariable Long id) {
        vehiculeService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // Atelier 8 : Affectation / Désaffectation d'équipements

    @PostMapping("/{id}/equipements/{equipementId}")
    @Operation(summary = "Affecter un équipement à un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement affecté avec succès"),
            @ApiResponse(responseCode = "400", description = "Équipement déjà affecté à ce véhicule"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    public VehiculeResponseDTO affecterEquipement(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id,
            @Parameter(description = "Identifiant de l'équipement") @PathVariable Long equipementId
    ) {
        return vehiculeService.affecterEquipement(id, equipementId);
    }

    @DeleteMapping("/{id}/equipements/{equipementId}")
    @Operation(summary = "Retirer un équipement d'un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Équipement retiré avec succès"),
            @ApiResponse(responseCode = "400", description = "Équipement non affecté à ce véhicule"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou équipement introuvable")
    })
    public VehiculeResponseDTO desaffecterEquipement(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long id,
            @Parameter(description = "Identifiant de l'équipement") @PathVariable Long equipementId
    ) {
        return vehiculeService.desaffecterEquipement(id, equipementId);
    }

    // Atelier 9 — Étape 6 : Méthodes avec Keywords (K1 à K10)

    @GetMapping("/recherche/marque/{marque}")
    @Operation(summary = "K1 — Rechercher les véhicules d'une marque")
    public List<VehiculeResumeDTO> findByMarque(@PathVariable String marque) {
        return vehiculeService.findByMarque(marque);
    }

    @GetMapping("/recherche/categorie/{categorie}/statut/{statut}")
    @Operation(summary = "K2 — Rechercher les véhicules d'une catégorie et d'un statut")
    public List<VehiculeResumeDTO> findByCategorieAndStatut(
            @PathVariable CategorieVehicule categorie,
            @PathVariable StatutVehicule statut
    ) {
        return vehiculeService.findByCategorieAndStatut(categorie, statut);
    }

    @GetMapping("/recherche/tarif/{min}/{max}")
    @Operation(summary = "K3 — Rechercher les véhicules par plage de tarif triés par tarif croissant")
    public List<VehiculeResumeDTO> findByTarifBetween(
            @PathVariable BigDecimal min,
            @PathVariable BigDecimal max
    ) {
        return vehiculeService.findByTarifBetween(min, max);
    }

    @GetMapping("/recherche/modele/{motCle}")
    @Operation(summary = "K4 — Rechercher les véhicules dont le modèle contient un mot-clé (insensible à la casse)")
    public List<VehiculeResumeDTO> findByModeleContaining(@PathVariable String motCle) {
        return vehiculeService.findByModeleContaining(motCle);
    }

    @GetMapping("/recherche/categories/{categories}")
    @Operation(summary = "K5 — Rechercher les véhicules appartenant à une liste de catégories")
    public List<VehiculeResumeDTO> findByCategorieIn(@PathVariable List<CategorieVehicule> categories) {
        return vehiculeService.findByCategorieIn(categories);
    }

    @GetMapping("/recherche/immatriculation/{immatriculation}/existe")
    @Operation(summary = "K6 — Vérifier si une immatriculation existe déjà")
    public boolean existsByImmatriculation(@PathVariable String immatriculation) {
        return vehiculeService.existsByImmatriculation(immatriculation);
    }

    @GetMapping("/recherche/statut/{statut}/count")
    @Operation(summary = "K7 — Compter le nombre de véhicules dans un statut")
    public long countByStatut(@PathVariable StatutVehicule statut) {
        return vehiculeService.countByStatut(statut);
    }

    @GetMapping("/recherche/moins-chers")
    @Operation(summary = "K8 — Récupérer les 3 véhicules les moins chers")
    public List<VehiculeResumeDTO> findTop3MoinsChers() {
        return vehiculeService.findTop3MoinsChers();
    }

    @GetMapping("/recherche/agence/{agenceId}")
    @Operation(summary = "K9 — Rechercher les véhicules d'une agence par son identifiant")
    public List<VehiculeResumeDTO> findByAgence(@PathVariable Long agenceId) {
        return vehiculeService.findByAgence(agenceId);
    }

    @GetMapping("/recherche/sans-agence")
    @Operation(summary = "K10 — Rechercher les véhicules sans agence")
    public List<VehiculeResumeDTO> findSansAgence() {
        return vehiculeService.findSansAgence();
    }

    // Atelier 9 — Étape 7 : Méthodes avec jointures JPQL (J1 à J8)

    @GetMapping("/ville/{ville}")
    @Operation(summary = "J1 — Rechercher les véhicules des agences d'une ville")
    public List<VehiculeResumeDTO> findByVilleAgence(@PathVariable String ville) {
        return vehiculeService.findByVilleAgence(ville);
    }

    @GetMapping("/equipement/{libelle}")
    @Operation(summary = "J2 — Rechercher les véhicules possédant un équipement donné")
    public List<VehiculeResumeDTO> findByEquipement(@PathVariable String libelle) {
        return vehiculeService.findByEquipement(libelle);
    }

    @GetMapping("/equipements/minimum/{n}")
    @Operation(summary = "J3 — Rechercher les véhicules possédant au moins N équipements")
    public List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(@PathVariable long n) {
        return vehiculeService.findAvecAuMoinsNEquipements(n);
    }

    @GetMapping("/client/{clientId}")
    @Operation(summary = "J4 — Rechercher les véhicules déjà réservés par un client")
    public List<VehiculeResumeDTO> findReservesParClient(@PathVariable Long clientId) {
        return vehiculeService.findReservesParClient(clientId);
    }

    @GetMapping("/jamais-reserves")
    @Operation(summary = "J5 — Rechercher les véhicules jamais réservés")
    public List<VehiculeResumeDTO> findJamaisReserves() {
        return vehiculeService.findJamaisReserves();
    }

    @GetMapping("/maintenance/{date}")
    @Operation(summary = "J6 — Rechercher les véhicules en maintenance à une date donnée (yyyy-MM-dd)")
    public List<VehiculeResumeDTO> findEnMaintenanceLe(
            @Parameter(description = "Date au format yyyy-MM-dd")
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date
    ) {
        return vehiculeService.findEnMaintenanceLe(date);
    }

    @GetMapping("/par-agence/count")
    @Operation(summary = "J8 — Compter le nombre de véhicules par agence (projection DTO)")
    public List<NbVehiculesAgenceDTO> compterParAgence() {
        return vehiculeService.compterParAgence();
    }
}
