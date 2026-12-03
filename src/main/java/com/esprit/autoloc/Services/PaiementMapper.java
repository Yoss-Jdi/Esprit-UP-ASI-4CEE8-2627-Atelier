package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Paiement;
import com.esprit.autoloc.dto.PaiementDTO;

public interface PaiementMapper {
    PaiementDTO convertToDTO(Paiement paiement);

    Paiement convertToEntity(PaiementDTO paiementDTO);
}
