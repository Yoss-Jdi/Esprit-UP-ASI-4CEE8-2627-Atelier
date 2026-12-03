package com.esprit.autoloc.Services;

import java.util.List;
import com.esprit.autoloc.dto.ContratDTO;

public interface IContratService {

    ContratDTO create(ContratDTO contratDTO);

    ContratDTO findById(Long id);

    List<ContratDTO> findAll();

    ContratDTO update(Long id, ContratDTO contratDTO);

    void deleteById(Long id);
}
