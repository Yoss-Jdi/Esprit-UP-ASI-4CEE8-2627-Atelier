package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Vehicule;
import com.esprit.autoloc.dto.VehiculeDTO;

public interface VehiculeMapper {
    VehiculeDTO convertToDTO(Vehicule vehicule);

    Vehicule convertToEntity(VehiculeDTO vehiculeDTO);
}
