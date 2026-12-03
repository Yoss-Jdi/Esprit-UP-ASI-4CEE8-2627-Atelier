package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Agence;
import com.esprit.autoloc.dto.AgenceDTO;
import org.springframework.stereotype.Component;

@Component
public class AgenceMapperImpl implements AgenceMapper {
    @Override
    public AgenceDTO convertToDTO(Agence agence) {
        return new AgenceDTO(agence.getIdAgence(), agence.getNom(), agence.getVille(),
                agence.getAdresse(), agence.getTelephone());
    }

    @Override
    public Agence convertToEntity(AgenceDTO agenceDTO) {
        Agence agence = new Agence();
        agence.setIdAgence(agenceDTO.getIdAgence());
        agence.setNom(agenceDTO.getNom());
        agence.setVille(agenceDTO.getVille());
        agence.setAdresse(agenceDTO.getAdresse());
        agence.setTelephone(agenceDTO.getTelephone());
        return agence;
    }
}
