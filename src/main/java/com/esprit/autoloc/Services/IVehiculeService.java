package com.esprit.autoloc.Services;

import java.util.List;
import java.math.BigDecimal;
import com.esprit.autoloc.dto.VehiculeDTO;

public interface IVehiculeService {

    VehiculeDTO create(VehiculeDTO vehiculeDTO);

    VehiculeDTO findById(Long id);

    List<VehiculeDTO> findAll();

    List<VehiculeDTO> findByMarque(String marque);

    List<VehiculeDTO> findByMarqueContaining(String marque);

    List<VehiculeDTO> findByTarifJournalierGreaterThan(BigDecimal tarifJournalier);

    List<VehiculeDTO> findByMarqueAndStatutDisponible(String marque);

    List<VehiculeDTO> findAvailableOrderByTarifJournalierAsc();

    VehiculeDTO update(Long id, VehiculeDTO vehiculeDTO);

    void deleteById(Long id);

    VehiculeDTO affecterVehicule(Long idVehicule, Long idAgence);

    VehiculeDTO affecterEquipement(Long idVehicule, Long idEquipement);

    VehiculeDTO desaffecterEquipement(Long idVehicule, Long idEquipement);
}
