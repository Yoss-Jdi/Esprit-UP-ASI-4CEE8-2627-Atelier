package com.esprit.autoloc.Services;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.esprit.autoloc.Entities.Agence;
import com.esprit.autoloc.dto.AgenceDTO;
import com.esprit.autoloc.exception.ResourceNotFoundException;
import com.esprit.autoloc.Repositories.IAgenceRepository;

@Service
@RequiredArgsConstructor
public class AgenceServiceImpl implements IAgenceService {

    private final IAgenceRepository agenceRepository;
    private final AgenceMapper agenceMapper;

    @Override
    public AgenceDTO create(AgenceDTO agenceDTO) {
        Agence agence = agenceMapper.convertToEntity(agenceDTO);
        if (agence.getIdAgence() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau agence ne doit pas avoir d'identifiant");
        }
        valider(agence);
        return agenceMapper.convertToDTO(agenceRepository.save(agence));
    }

    @Override
    public AgenceDTO findById(Long id) {
        return agenceRepository.findById(id)
                .map(agenceMapper::convertToDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
    }

    @Override
    public List<AgenceDTO> findAll() {
        return agenceRepository.findAll().stream().map(agenceMapper::convertToDTO).toList();
    }

    @Override
    public AgenceDTO update(Long id, AgenceDTO agenceDTO) {
        Agence agence = agenceMapper.convertToEntity(agenceDTO);
        valider(agence);
        Agence existant = agenceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", id));
        existant.setNom(agence.getNom());
        existant.setVille(agence.getVille());
        existant.setAdresse(agence.getAdresse());
        existant.setTelephone(agence.getTelephone());
        return agenceMapper.convertToDTO(agenceRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!agenceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Agence", id);
        }
        agenceRepository.deleteById(id);
    }

    private void valider(Agence agence) {
        if (agence.getNom() == null || agence.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'agence obligatoire");
        }

        if (agence.getVille() == null || agence.getVille().isBlank()) {
            throw new IllegalArgumentException("La ville de l'agence obligatoire");
        }
    }
}
