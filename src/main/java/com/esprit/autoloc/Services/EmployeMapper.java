package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Employe;
import com.esprit.autoloc.dto.EmployeDTO;

public interface EmployeMapper {
    EmployeDTO convertToDTO(Employe employe);

    Employe convertToEntity(EmployeDTO employeDTO);
}
