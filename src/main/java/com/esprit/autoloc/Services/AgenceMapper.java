package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Agence;
import com.esprit.autoloc.dto.AgenceDTO;

public interface AgenceMapper {
    AgenceDTO convertToDTO(Agence agence);

    Agence convertToEntity(AgenceDTO agenceDTO);
}
