package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Maintenance;
import com.esprit.autoloc.Entities.Vehicule;
import com.esprit.autoloc.dto.MaintenanceDTO;
import org.springframework.stereotype.Component;

@Component
public class MaintenanceMapperImpl implements MaintenanceMapper {
    @Override
    public MaintenanceDTO convertToDTO(Maintenance maintenance) {
        Long vehiculeId = maintenance.getVehicule() == null
                ? null : maintenance.getVehicule().getIdVehicule();
        return new MaintenanceDTO(maintenance.getIdMaintenance(), maintenance.getDateDebut(),
                maintenance.getDateFin(), maintenance.getDescription(), vehiculeId);
    }

    @Override
    public Maintenance convertToEntity(MaintenanceDTO maintenanceDTO) {
        Maintenance maintenance = new Maintenance();
        maintenance.setIdMaintenance(maintenanceDTO.getIdMaintenance());
        maintenance.setDateDebut(maintenanceDTO.getDateDebut());
        maintenance.setDateFin(maintenanceDTO.getDateFin());
        maintenance.setDescription(maintenanceDTO.getDescription());
        if (maintenanceDTO.getVehiculeId() != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(maintenanceDTO.getVehiculeId());
            maintenance.setVehicule(vehicule);
        }
        return maintenance;
    }
}
