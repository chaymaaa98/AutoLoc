package tn.esprit.chaymagjimacce11.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.chaymagjimacce11.domain.Contrat;
import tn.esprit.chaymagjimacce11.domain.Paiement;
import tn.esprit.chaymagjimacce11.domain.Reservation;
import tn.esprit.chaymagjimacce11.exception.ResourceNotFoundException;
import tn.esprit.chaymagjimacce11.repository.IContratRepository;
import tn.esprit.chaymagjimacce11.repository.IPaiementRepository;
import tn.esprit.chaymagjimacce11.repository.IReservationRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContratServiceImpl implements IContratService {

    private final IContratRepository contratRepository;
    private final IReservationRepository reservationRepository;
    private final IPaiementRepository paiementRepository;

    private void validerContrat(Contrat contrat) {
        if (contrat.getDateSignature() == null) {
            throw new IllegalArgumentException("La date de signature du contrat est obligatoire");
        }
        if (contrat.getMontantTotal() == null || contrat.getMontantTotal().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Le montant total d'un contrat ne peut pas être négatif");
        }
    }

    private void validerPaiement(Paiement paiement) {
        if (paiement.getIdPaiement() != null) {
            throw new IllegalArgumentException("Un nouveau paiement ne doit pas avoir d'identifiant");
        }
        if (paiement.getMontant() == null || paiement.getMontant().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Le montant d'un paiement doit être strictement positif");
        }
        if (paiement.getDatePaiement() == null) {
            throw new IllegalArgumentException("La date de paiement est obligatoire");
        }
        if (paiement.getModePaiement() == null) {
            throw new IllegalArgumentException("Le mode de paiement est obligatoire");
        }
    }

    @Override
    @Transactional
    public Contrat create(Contrat contrat) {
        if (contrat.getIdContrat() != null) {
            throw new IllegalArgumentException("Un nouveau contrat ne doit pas avoir d'identifiant");
        }
        validerContrat(contrat);
        if (contrat.getPaiements() != null) {
            for (Paiement p : contrat.getPaiements()) {
                validerPaiement(p);
                p.setContrat(contrat);
            }
        }
        return contratRepository.save(contrat);
    }

    @Override
    @Transactional(readOnly = true)
    public Contrat findById(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
        contrat.getPaiements().size();
        return contrat;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Contrat> findAll() {
        List<Contrat> contrats = contratRepository.findAll();
        contrats.forEach(c -> c.getPaiements().size());
        return contrats;
    }

    @Override
    @Transactional
    public Contrat update(Long id, Contrat contrat) {
        Contrat existant = findById(id);
        validerContrat(contrat);
        existant.setDateSignature(contrat.getDateSignature());
        existant.setMontantTotal(contrat.getMontantTotal());
        existant.setValide(contrat.isValide());
        if (contrat.getReservation() != null) {
            existant.setReservation(contrat.getReservation());
        }
        return contratRepository.save(existant);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Contrat contrat = contratRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", id));
        if (contrat.getReservation() != null) {
            contrat.getReservation().setContrat(null);
        }
        contratRepository.delete(contrat);
    }

    @Override
    @Transactional
    public Contrat creerContrat(Long reservationId, Contrat contrat) {
        if (contrat.getIdContrat() != null) {
            throw new IllegalArgumentException("Un nouveau contrat ne doit pas avoir d'identifiant");
        }
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", reservationId));
        if (reservation.getContrat() != null) {
            throw new IllegalArgumentException("Cette réservation possède déjà un contrat");
        }
        validerContrat(contrat);

        reservation.assignerContrat(contrat);
        List<Paiement> paiements = List.copyOf(contrat.getPaiements());
        contrat.getPaiements().clear();
        Contrat saved = contratRepository.save(contrat);

        for (Paiement p : paiements) {
            validerPaiement(p);
            saved.addPaiement(p);
        }
        return contratRepository.save(saved);
    }

    @Override
    @Transactional
    public Contrat ajouterPaiement(Long contratId, Paiement paiement) {
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", contratId));
        validerPaiement(paiement);
        contrat.addPaiement(paiement);
        Contrat saved = contratRepository.save(contrat);
        saved.getPaiements().size();
        return saved;
    }

    @Override
    @Transactional
    public Contrat retirerPaiement(Long contratId, Long paiementId) {
        Contrat contrat = contratRepository.findById(contratId)
                .orElseThrow(() -> new ResourceNotFoundException("Contrat", contratId));
        Paiement paiement = paiementRepository.findById(paiementId)
                .orElseThrow(() -> new ResourceNotFoundException("Paiement", paiementId));

        if (!contrat.getPaiements().contains(paiement)) {
            throw new IllegalArgumentException("Ce paiement n'appartient pas au contrat " + contratId);
        }
        contrat.removePaiement(paiement);
        contrat.getPaiements().size();
        return contrat;
    }
}
