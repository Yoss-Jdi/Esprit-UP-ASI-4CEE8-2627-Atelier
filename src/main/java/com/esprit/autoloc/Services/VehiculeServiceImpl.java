package com.esprit.autoloc.Services;

import java.math.BigDecimal;
import java.util.List;

import com.esprit.autoloc.Entities.Agence;
import com.esprit.autoloc.Entities.Equipement;
import com.esprit.autoloc.Entities.StatutVehicule;
import com.esprit.autoloc.Repositories.IAgenceRepository;
import com.esprit.autoloc.Repositories.IEquipementRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.esprit.autoloc.Entities.Vehicule;
import com.esprit.autoloc.dto.VehiculeDTO;
import com.esprit.autoloc.exception.ResourceNotFoundException;
import com.esprit.autoloc.Repositories.IVehiculeRepository;

@Service
@RequiredArgsConstructor
public class VehiculeServiceImpl implements IVehiculeService {

    private final IVehiculeRepository vehiculeRepository;
    private final IAgenceRepository agenceRepository;
    private final IEquipementRepository equipementRepository;
    private final VehiculeMapper vehiculeMapper;

    @Override
    public VehiculeDTO create(VehiculeDTO vehiculeDTO) {
        Vehicule vehicule = vehiculeMapper.convertToEntity(vehiculeDTO);
        if (vehicule.getIdVehicule() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau vehicule ne doit pas avoir d'identifiant");
        }
        valider(vehicule);
        return vehiculeMapper.convertToDTO(vehiculeRepository.save(vehicule));
    }

    @Override
    public VehiculeDTO findById(Long id) {
        return vehiculeRepository.findById(id)
                .map(vehiculeMapper::convertToDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
    }

    @Override
    public List<VehiculeDTO> findAll() {
        return vehiculeRepository.findAll().stream().map(vehiculeMapper::convertToDTO).toList();
    }

    @Override
    public List<VehiculeDTO> findByMarque(String marque) {
        return vehiculeRepository.findByMarque(marque).stream()
                .map(vehiculeMapper::convertToDTO).toList();
    }

    @Override
    public List<VehiculeDTO> findByMarqueContaining(String marque) {
        return vehiculeRepository.findByMarqueContaining(marque).stream()
                .map(vehiculeMapper::convertToDTO).toList();
    }

    @Override
    public List<VehiculeDTO> findByTarifJournalierGreaterThan(BigDecimal tarifJournalier) {
        return vehiculeRepository.findByTarifJournalierGreaterThan(tarifJournalier).stream()
                .map(vehiculeMapper::convertToDTO).toList();
    }

    @Override
    public List<VehiculeDTO> findByMarqueAndStatutDisponible(String marque) {
        return vehiculeRepository.findByMarqueAndStatut(marque, StatutVehicule.DISPONIBLE).stream()
                .map(vehiculeMapper::convertToDTO).toList();
    }

    @Override
    public List<VehiculeDTO> findAvailableOrderByTarifJournalierAsc() {
        return vehiculeRepository.findByStatutOrderByTarifJournalierAsc(StatutVehicule.DISPONIBLE)
                .stream().map(vehiculeMapper::convertToDTO).toList();
    }

    @Override
    public VehiculeDTO update(Long id, VehiculeDTO vehiculeDTO) {
        Vehicule vehicule = vehiculeMapper.convertToEntity(vehiculeDTO);
        valider(vehicule);
        Vehicule existant = vehiculeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", id));
        existant.setImmatriculation(vehicule.getImmatriculation());
        existant.setMarque(vehicule.getMarque());
        existant.setModele(vehicule.getModele());
        existant.setCategorie(vehicule.getCategorie());
        existant.setTarifJournalier(vehicule.getTarifJournalier());
        existant.setStatut(vehicule.getStatut());
        return vehiculeMapper.convertToDTO(vehiculeRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!vehiculeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Vehicule", id);
        }
        vehiculeRepository.deleteById(id);
    }

    private void valider(Vehicule vehicule) {
        if (vehicule.getTarifJournalier() != null && vehicule.getTarifJournalier().signum() < 0) {
            throw new IllegalArgumentException("Le tarif journalier ne peut pas être négatif");
        }
    }

    @Override
    @Transactional
    public VehiculeDTO affecterVehicule(Long idVehicule, Long idAgence) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", idVehicule));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        vehicule.setAgence(agence);
        return vehiculeMapper.convertToDTO(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDTO affecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));
        if (vehicule.getEquipements().contains(equipement)) {
            throw new IllegalArgumentException("Cet équipement est déjà installé sur le véhicule");
        }
        vehicule.getEquipements().add(equipement);
        return vehiculeMapper.convertToDTO(vehiculeRepository.save(vehicule));
    }

    @Override
    @Transactional
    public VehiculeDTO desaffecterEquipement(Long idVehicule, Long idEquipement) {
        Vehicule vehicule = vehiculeRepository.findById(idVehicule)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicule", idVehicule));
        Equipement equipement = equipementRepository.findById(idEquipement)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", idEquipement));
        if (!vehicule.getEquipements().remove(equipement)) {
            throw new IllegalArgumentException("Cet équipement n'est pas installé sur le véhicule");
        }
        return vehiculeMapper.convertToDTO(vehiculeRepository.save(vehicule));
    }
}
