package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Contrat;
import com.esprit.autoloc.dto.ContratDTO;

public interface ContratMapper {
    ContratDTO convertToDTO(Contrat contrat);

    Contrat convertToEntity(ContratDTO contratDTO);
}
