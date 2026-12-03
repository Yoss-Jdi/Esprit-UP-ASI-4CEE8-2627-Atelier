package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Equipement;
import com.esprit.autoloc.dto.EquipementDTO;

public interface EquipementMapper {
    EquipementDTO convertToDTO(Equipement equipement);

    Equipement convertToEntity(EquipementDTO equipementDTO);
}
