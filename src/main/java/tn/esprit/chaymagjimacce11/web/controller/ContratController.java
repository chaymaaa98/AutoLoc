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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.chaymagjimacce11.domain.Contrat;
import tn.esprit.chaymagjimacce11.domain.Paiement;
import tn.esprit.chaymagjimacce11.service.IContratService;

import java.util.List;

@RestController
@RequestMapping("/contrats")
@RequiredArgsConstructor
@Tag(name = "Contrats", description = "Gestion des contrats et de leurs paiements")
public class ContratController {

    private final IContratService contratService;

    @GetMapping
    @Operation(summary = "Lister tous les contrats")
    @ApiResponse(responseCode = "200", description = "Liste des contrats récupérée")
    public List<Contrat> findAll() {
        return contratService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter un contrat par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contrat trouvé"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    public Contrat findById(@Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        return contratService.findById(id);
    }

    @PostMapping("/{id}/paiements")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Ajouter un paiement à un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Paiement ajouté au contrat"),
            @ApiResponse(responseCode = "400", description = "Données de paiement invalides"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    public Contrat ajouterPaiement(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id,
            @RequestBody Paiement paiement
    ) {
        return contratService.ajouterPaiement(id, paiement);
    }

    @DeleteMapping("/{id}/paiements/{paiementId}")
    @Operation(summary = "Retirer (supprimer) un paiement d'un contrat")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Paiement retiré et supprimé"),
            @ApiResponse(responseCode = "400", description = "Le paiement n'appartient pas à ce contrat"),
            @ApiResponse(responseCode = "404", description = "Contrat ou paiement introuvable")
    })
    public Contrat retirerPaiement(
            @Parameter(description = "Identifiant du contrat") @PathVariable Long id,
            @Parameter(description = "Identifiant du paiement") @PathVariable Long paiementId
    ) {
        return contratService.retirerPaiement(id, paiementId);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer un contrat et ses paiements (cascade)")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Contrat et ses paiements supprimés"),
            @ApiResponse(responseCode = "404", description = "Contrat introuvable")
    })
    public void deleteById(@Parameter(description = "Identifiant du contrat") @PathVariable Long id) {
        contratService.deleteById(id);
    }
}
