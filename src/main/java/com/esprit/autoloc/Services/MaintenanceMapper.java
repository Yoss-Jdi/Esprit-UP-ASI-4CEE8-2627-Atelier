package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Maintenance;
import com.esprit.autoloc.dto.MaintenanceDTO;

public interface MaintenanceMapper {
    MaintenanceDTO convertToDTO(Maintenance maintenance);

    Maintenance convertToEntity(MaintenanceDTO maintenanceDTO);
}
