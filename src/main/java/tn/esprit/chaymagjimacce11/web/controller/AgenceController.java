package tn.esprit.chaymagjimacce11.web.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.chaymagjimacce11.domain.Agence;
import tn.esprit.chaymagjimacce11.domain.Employe;
import tn.esprit.chaymagjimacce11.service.IAgenceService;

import java.util.List;

@RestController
@RequestMapping("/agences")
@RequiredArgsConstructor
@Tag(name = "Agences", description = "Gestion des agences de location")
public class AgenceController {

    private final IAgenceService agenceService;

    @GetMapping
    @Operation(summary = "Lister toutes les agences")
    @ApiResponse(responseCode = "200", description = "Liste des agences récupérée avec succès")
    public List<Agence> findAll() {
        return agenceService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une agence par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence trouvée"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    public Agence findById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return agenceService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une nouvelle agence")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Agence créée avec succès"),
            @ApiResponse(responseCode = "400", description = "Données invalides ou présence d'un identifiant")
    })
    public Agence create(@RequestBody Agence agence) {
        return agenceService.create(agence);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Modifier une agence existante")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Agence modifiée avec succès"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable"),
            @ApiResponse(responseCode = "400", description = "Données invalides")
    })
    public Agence update(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long id,
            @RequestBody Agence agence
    ) {
        return agenceService.update(id, agence);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une agence par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Agence supprimée avec succès"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    public void deleteById(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        agenceService.deleteById(id);
    }

    @GetMapping("/{id}/employes")
    @Operation(summary = "Lister les employés d'une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employés de l'agence récupérés"),
            @ApiResponse(responseCode = "404", description = "Agence introuvable")
    })
    public List<Employe> findEmployes(@Parameter(description = "Identifiant de l'agence") @PathVariable Long id) {
        return agenceService.findEmployesByAgence(id);
    }

    @PostMapping("/{agenceId}/employes/{employeId}")
    @Operation(summary = "Affecter un employé à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé affecté à l'agence"),
            @ApiResponse(responseCode = "400", description = "Employé déjà affecté à cette agence"),
            @ApiResponse(responseCode = "404", description = "Agence ou employé introuvable")
    })
    public Agence affecterEmploye(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long agenceId,
            @Parameter(description = "Identifiant de l'employé") @PathVariable Long employeId
    ) {
        return agenceService.affecterEmploye(agenceId, employeId);
    }

    @DeleteMapping("/{agenceId}/employes/{employeId}")
    @Operation(summary = "Désaffecter un employé d'une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Employé désaffecté de l'agence"),
            @ApiResponse(responseCode = "400", description = "Employé non affecté à cette agence"),
            @ApiResponse(responseCode = "404", description = "Agence ou employé introuvable")
    })
    public Agence desaffecterEmploye(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long agenceId,
            @Parameter(description = "Identifiant de l'employé") @PathVariable Long employeId
    ) {
        return agenceService.desaffecterEmploye(agenceId, employeId);
    }

    @PostMapping("/{agenceId}/vehicules/{vehiculeId}")
    @Operation(summary = "Affecter un véhicule à une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule affecté à l'agence"),
            @ApiResponse(responseCode = "400", description = "Véhicule déjà affecté à cette agence"),
            @ApiResponse(responseCode = "404", description = "Agence ou véhicule introuvable")
    })
    public Agence affecterVehicule(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long agenceId,
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long vehiculeId
    ) {
        return agenceService.affecterVehicule(agenceId, vehiculeId);
    }

    @DeleteMapping("/{agenceId}/vehicules/{vehiculeId}")
    @Operation(summary = "Désaffecter un véhicule d'une agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule désaffecté de l'agence"),
            @ApiResponse(responseCode = "400", description = "Véhicule non affecté à cette agence"),
            @ApiResponse(responseCode = "404", description = "Agence ou véhicule introuvable")
    })
    public Agence desaffecterVehicule(
            @Parameter(description = "Identifiant de l'agence") @PathVariable Long agenceId,
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long vehiculeId
    ) {
        return agenceService.desaffecterVehicule(agenceId, vehiculeId);
    }

    @PutMapping("/vehicules/{vehiculeId}/transfert/{agenceCibleId}")
    @Operation(summary = "Transférer un véhicule vers une autre agence")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Véhicule transféré vers l'agence cible"),
            @ApiResponse(responseCode = "404", description = "Véhicule ou agence cible introuvable")
    })
    public Agence transfererVehicule(
            @Parameter(description = "Identifiant du véhicule") @PathVariable Long vehiculeId,
            @Parameter(description = "Identifiant de l'agence cible") @PathVariable Long agenceCibleId
    ) {
        return agenceService.transfererVehicule(vehiculeId, agenceCibleId);
    }
}
