package com.esprit.autoloc.Services;

import java.util.List;
import com.esprit.autoloc.dto.EmployeDTO;

public interface IEmployeService {

    EmployeDTO create(EmployeDTO employeDTO);

    EmployeDTO findById(Long id);

    List<EmployeDTO> findAll();

    EmployeDTO update(Long id, EmployeDTO employeDTO);

    void deleteById(Long id);

    EmployeDTO desaffecterEmploye(Long idEmploye);

    EmployeDTO affecterEmploye(Long idEmploye, Long idAgence);
}
