package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Equipement;
import com.esprit.autoloc.dto.EquipementDTO;
import org.springframework.stereotype.Component;

@Component
public class EquipementMapperImpl implements EquipementMapper {
    @Override
    public EquipementDTO convertToDTO(Equipement equipement) {
        return new EquipementDTO(equipement.getIdEquipement(), equipement.getLibelle());
    }

    @Override
    public Equipement convertToEntity(EquipementDTO equipementDTO) {
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(equipementDTO.getIdEquipement());
        equipement.setLibelle(equipementDTO.getLibelle());
        return equipement;
    }
}
