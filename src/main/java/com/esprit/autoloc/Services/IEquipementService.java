package com.esprit.autoloc.Services;

import java.util.List;
import com.esprit.autoloc.dto.EquipementDTO;

public interface IEquipementService {

    EquipementDTO create(EquipementDTO equipementDTO);

    EquipementDTO findById(Long id);

    List<EquipementDTO> findAll();

    EquipementDTO update(Long id, EquipementDTO equipementDTO);

    void deleteById(Long id);
}
