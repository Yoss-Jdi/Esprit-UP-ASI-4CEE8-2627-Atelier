package com.esprit.autoloc.Services;

import java.util.List;
import com.esprit.autoloc.dto.PaiementDTO;

public interface IPaiementService {

    PaiementDTO findById(Long id);

    List<PaiementDTO> findAll();
}
