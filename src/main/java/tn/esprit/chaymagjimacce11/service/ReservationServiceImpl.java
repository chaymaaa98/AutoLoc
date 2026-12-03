package tn.esprit.chaymagjimacce11.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.chaymagjimacce11.domain.Client;
import tn.esprit.chaymagjimacce11.domain.Reservation;
import tn.esprit.chaymagjimacce11.domain.Vehicule;
import tn.esprit.chaymagjimacce11.exception.ResourceNotFoundException;
import tn.esprit.chaymagjimacce11.repository.IClientRepository;
import tn.esprit.chaymagjimacce11.repository.IReservationRepository;
import tn.esprit.chaymagjimacce11.repository.IVehiculeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final IClientRepository clientRepository;
    private final IVehiculeRepository vehiculeRepository;

    private void validerReservation(Reservation reservation) {
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null
                && reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin ne peut pas être antérieure à la date de début");
        }
    }

    @Override
    @Transactional
    public Reservation create(Reservation reservation) {
        if (reservation.getIdReservation() != null) {
            throw new IllegalArgumentException("Une nouvelle réservation ne doit pas avoir d'identifiant");
        }
        validerReservation(reservation);
        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional
    public Reservation creerReservation(Long clientId, Long vehiculeId, Reservation reservation) {
        if (reservation.getIdReservation() != null) {
            throw new IllegalArgumentException("Une nouvelle réservation ne doit pas avoir d'identifiant");
        }
        validerReservation(reservation);
        Client client = clientRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client", clientId));
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));
        client.addReservation(reservation);
        vehicule.addReservation(reservation);
        return reservationRepository.save(reservation);
    }

    @Override
    @Transactional(readOnly = true)
    public Reservation findById(Long id) {
        Reservation r = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
        if (r.getVehicule() != null) r.getVehicule().getImmatriculation();
        if (r.getClient() != null) r.getClient().getNom();
        return r;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Reservation> findAll() {
        List<Reservation> list = reservationRepository.findAll();
        list.forEach(r -> {
            if (r.getVehicule() != null) r.getVehicule().getImmatriculation();
            if (r.getClient() != null) r.getClient().getNom();
        });
        return list;
    }

    @Override
    @Transactional
    public Reservation update(Long id, Reservation reservation) {
        Reservation existante = findById(id);
        validerReservation(reservation);
        existante.setDateDebut(reservation.getDateDebut());
        existante.setDateFin(reservation.getDateFin());
        existante.setStatut(reservation.getStatut());
        if (reservation.getVehicule() != null) {
            existante.setVehicule(reservation.getVehicule());
        }
        if (reservation.getClient() != null) {
            existante.setClient(reservation.getClient());
        }
        return reservationRepository.save(existante);
    }

    @Override
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }
}
