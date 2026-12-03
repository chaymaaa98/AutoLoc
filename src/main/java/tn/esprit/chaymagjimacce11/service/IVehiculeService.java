package tn.esprit.chaymagjimacce11.service;

import tn.esprit.chaymagjimacce11.domain.CategorieVehicule;
import tn.esprit.chaymagjimacce11.domain.StatutVehicule;
import tn.esprit.chaymagjimacce11.web.dto.NbVehiculesAgenceDTO;
import tn.esprit.chaymagjimacce11.web.dto.VehiculeRequestDTO;
import tn.esprit.chaymagjimacce11.web.dto.VehiculeResponseDTO;
import tn.esprit.chaymagjimacce11.web.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IVehiculeService {
    VehiculeResponseDTO create(VehiculeRequestDTO dto);
    VehiculeResponseDTO findById(Long id);
    List<VehiculeResumeDTO> findAll();
    VehiculeResponseDTO update(Long id, VehiculeRequestDTO dto);
    void deleteById(Long id);

    // Atelier 8 : ManyToMany Vehicule - Equipement
    VehiculeResponseDTO affecterEquipement(Long vehiculeId, Long equipementId);
    VehiculeResponseDTO desaffecterEquipement(Long vehiculeId, Long equipementId);

    // Atelier 9 — K1 à K10 (Keywords)
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarifBetween(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModeleContaining(String motCle);
    List<VehiculeResumeDTO> findByCategorieIn(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTop3MoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();

    // Atelier 9 — J1 à J8 (Jointures JPQL)
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();
}
