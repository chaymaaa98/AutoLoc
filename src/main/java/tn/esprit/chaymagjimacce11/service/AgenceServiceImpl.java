package tn.esprit.chaymagjimacce11.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tn.esprit.chaymagjimacce11.domain.Agence;
import tn.esprit.chaymagjimacce11.domain.Employe;
import tn.esprit.chaymagjimacce11.domain.Vehicule;
import tn.esprit.chaymagjimacce11.exception.ResourceNotFoundException;
import tn.esprit.chaymagjimacce11.repository.IAgenceRepository;
import tn.esprit.chaymagjimacce11.repository.IEmployeRepository;
import tn.esprit.chaymagjimacce11.repository.IVehiculeRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final IEmployeRepository employeRepository;
    private final IVehiculeRepository vehiculeRepository;

    private void validerAgence(Agence agence) {
        if (agence.getNom() == null || agence.getNom().trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom de l'agence ne peut pas être vide");
        }
        if (agence.getVille() == null || agence.getVille().trim().isEmpty()) {
            throw new IllegalArgumentException("La ville de l'agence ne peut pas être vide");
        }
        if (agence.getAdresse() == null || agence.getAdresse().trim().isEmpty()) {
            throw new IllegalArgumentException("L'adresse de l'agence ne peut pas être vide");
        }
    }

    @Override
    @Transactional
    public Agence create(Agence agence) {
        if (agence.getIdAgence() != null) {
            throw new IllegalArgumentException("Une nouvelle agence ne doit pas avoir d'identifiant");
        }
        validerAgence(agence);
        return agenceRepository.save(agence);
    }

    @Override
    @Transactional(readOnly = true)
    public Agence findById(Long id) {
        return agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Agence> findAll() {
        return agenceRepository.findAll();
    }

    @Override
    @Transactional
    public Agence update(Long id, Agence agence) {
        Agence existante = findById(id);
        validerAgence(agence);
        existante.setNom(agence.getNom());
        existante.setVille(agence.getVille());
        existante.setAdresse(agence.getAdresse());
        existante.setTelephone(agence.getTelephone());
        return agenceRepository.save(existante);
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        agenceRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Agence affecterEmploye(Long agenceId, Long employeId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", employeId));

        if (employe.getAgence() != null) {
            if (employe.getAgence().getIdAgence().equals(agenceId)) {
                throw new IllegalArgumentException("Cet employé est déjà affecté à cette agence");
            }
            employe.getAgence().removeEmploye(employe);
        }

        agence.addEmploye(employe);
        return agence;
    }

    @Override
    @Transactional
    public Agence desaffecterEmploye(Long agenceId, Long employeId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        Employe employe = employeRepository.findById(employeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", employeId));

        if (employe.getAgence() == null || !employe.getAgence().getIdAgence().equals(agenceId)) {
            throw new IllegalArgumentException("Cet employé n'est pas affecté à cette agence");
        }

        agence.removeEmploye(employe);
        return agence;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employe> findEmployesByAgence(Long agenceId) {
        Agence agence = findById(agenceId);
        return List.copyOf(agence.getEmployes());
    }

    @Override
    @Transactional
    public Agence affecterVehicule(Long agenceId, Long vehiculeId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));

        if (vehicule.getAgence() != null) {
            if (vehicule.getAgence().getIdAgence().equals(agenceId)) {
                throw new IllegalArgumentException("Ce véhicule est déjà affecté à cette agence");
            }
            vehicule.getAgence().removeVehicule(vehicule);
        }

        agence.addVehicule(vehicule);
        return agence;
    }

    @Override
    @Transactional
    public Agence desaffecterVehicule(Long agenceId, Long vehiculeId) {
        Agence agence = agenceRepository.findById(agenceId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceId));
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));

        if (vehicule.getAgence() == null || !vehicule.getAgence().getIdAgence().equals(agenceId)) {
            throw new IllegalArgumentException("Ce véhicule n'est pas affecté à cette agence");
        }

        agence.removeVehicule(vehicule);
        return agence;
    }

    @Override
    @Transactional
    public Agence transfererVehicule(Long vehiculeId, Long agenceCibleId) {
        Vehicule vehicule = vehiculeRepository.findById(vehiculeId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", vehiculeId));
        Agence cible = agenceRepository.findById(agenceCibleId)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", agenceCibleId));

        if (vehicule.getAgence() != null) {
            vehicule.getAgence().removeVehicule(vehicule);
        }
        cible.addVehicule(vehicule);
        return cible;
    }
}
