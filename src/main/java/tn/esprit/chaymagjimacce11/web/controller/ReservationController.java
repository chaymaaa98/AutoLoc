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
import tn.esprit.chaymagjimacce11.domain.Reservation;
import tn.esprit.chaymagjimacce11.service.IContratService;
import tn.esprit.chaymagjimacce11.service.IReservationService;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
@Tag(name = "Réservations", description = "Gestion des réservations et établissement des contrats")
public class ReservationController {

    private final IReservationService reservationService;
    private final IContratService contratService;

    @GetMapping
    @Operation(summary = "Lister toutes les réservations")
    @ApiResponse(responseCode = "200", description = "Liste des réservations récupérée")
    public List<Reservation> findAll() {
        return reservationService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Consulter une réservation par son identifiant")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Réservation trouvée"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    public Reservation findById(@Parameter(description = "Identifiant de la réservation") @PathVariable Long id) {
        return reservationService.findById(id);
    }

    @PostMapping("/clients/{clientId}/vehicules/{vehiculeId}")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Créer une réservation pour un client et un véhicule")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Réservation créée"),
            @ApiResponse(responseCode = "400", description = "Dates invalides"),
            @ApiResponse(responseCode = "404", description = "Client ou véhicule introuvable")
    })
    public Reservation creerReservation(
            @PathVariable Long clientId,
            @PathVariable Long vehiculeId,
            @RequestBody Reservation reservation
    ) {
        return reservationService.creerReservation(clientId, vehiculeId, reservation);
    }

    @PostMapping("/{id}/contrat")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Établir le contrat (avec paiements éventuels) d'une réservation")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contrat créé"),
            @ApiResponse(responseCode = "400", description = "Réservation possède déjà un contrat ou données invalides"),
            @ApiResponse(responseCode = "404", description = "Réservation introuvable")
    })
    public Contrat creerContrat(
            @Parameter(description = "Identifiant de la réservation") @PathVariable Long id,
            @RequestBody Contrat contrat
    ) {
        return contratService.creerContrat(id, contrat);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Supprimer une réservation")
    public void deleteById(@PathVariable Long id) {
        reservationService.deleteById(id);
    }
}
