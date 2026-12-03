package com.esprit.autoloc.Services;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.esprit.autoloc.Entities.Equipement;
import com.esprit.autoloc.dto.EquipementDTO;
import com.esprit.autoloc.exception.ResourceNotFoundException;
import com.esprit.autoloc.Repositories.IEquipementRepository;

@Service
@RequiredArgsConstructor
public class EquipementServiceImpl implements IEquipementService {

    private final IEquipementRepository equipementRepository;
    private final EquipementMapper equipementMapper;

    @Override
    public EquipementDTO create(EquipementDTO equipementDTO) {
        Equipement equipement = equipementMapper.convertToEntity(equipementDTO);
        if (equipement.getIdEquipement() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau equipement ne doit pas avoir d'identifiant");
        }
        valider(equipement);
        return equipementMapper.convertToDTO(equipementRepository.save(equipement));
    }

    @Override
    public EquipementDTO findById(Long id) {
        return equipementRepository.findById(id)
                .map(equipementMapper::convertToDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
    }

    @Override
    public List<EquipementDTO> findAll() {
        return equipementRepository.findAll().stream().map(equipementMapper::convertToDTO).toList();
    }

    @Override
    public EquipementDTO update(Long id, EquipementDTO equipementDTO) {
        Equipement equipement = equipementMapper.convertToEntity(equipementDTO);
        valider(equipement);
        Equipement existant = equipementRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Equipement", id));
        existant.setLibelle(equipement.getLibelle());
        return equipementMapper.convertToDTO(equipementRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!equipementRepository.existsById(id)) {
            throw new ResourceNotFoundException("Equipement", id);
        }
        equipementRepository.deleteById(id);
    }

    private void valider(Equipement equipement) {
        if (equipement.getLibelle() == null || equipement.getLibelle().isBlank()) {
            throw new IllegalArgumentException("Le libellé de l'équipement obligatoire");
        }
    }
}
