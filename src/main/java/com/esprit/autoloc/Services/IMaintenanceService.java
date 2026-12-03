package com.esprit.autoloc.Services;

import java.util.List;
import com.esprit.autoloc.dto.MaintenanceDTO;

public interface IMaintenanceService {

    MaintenanceDTO create(MaintenanceDTO maintenanceDTO);

    MaintenanceDTO findById(Long id);

    List<MaintenanceDTO> findAll();

    MaintenanceDTO update(Long id, MaintenanceDTO maintenanceDTO);

    void deleteById(Long id);
}
