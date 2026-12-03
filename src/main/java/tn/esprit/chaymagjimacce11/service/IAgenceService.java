package tn.esprit.chaymagjimacce11.service;

import tn.esprit.chaymagjimacce11.domain.Agence;
import tn.esprit.chaymagjimacce11.domain.Employe;

import java.util.List;

public interface IAgenceService {
    Agence create(Agence agence);
    Agence findById(Long id);
    List<Agence> findAll();
    Agence update(Long id, Agence agence);
    void deleteById(Long id);
    Agence affecterEmploye(Long agenceId, Long employeId);
    Agence desaffecterEmploye(Long agenceId, Long employeId);
    List<Employe> findEmployesByAgence(Long agenceId);
    Agence affecterVehicule(Long agenceId, Long vehiculeId);
    Agence desaffecterVehicule(Long agenceId, Long vehiculeId);
    Agence transfererVehicule(Long vehiculeId, Long agenceCibleId);
}
