package com.esprit.autoloc.Services;

import java.util.List;
import com.esprit.autoloc.dto.AgenceDTO;

public interface IAgenceService {

    AgenceDTO create(AgenceDTO agenceDTO);

    AgenceDTO findById(Long id);

    List<AgenceDTO> findAll();

    AgenceDTO update(Long id, AgenceDTO agenceDTO);

    void deleteById(Long id);
}
