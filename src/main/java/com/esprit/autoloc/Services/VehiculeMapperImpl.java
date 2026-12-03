package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Agence;
import com.esprit.autoloc.Entities.Vehicule;
import com.esprit.autoloc.dto.VehiculeDTO;
import org.springframework.stereotype.Component;

@Component
public class VehiculeMapperImpl implements VehiculeMapper {
    @Override
    public VehiculeDTO convertToDTO(Vehicule vehicule) {
        Long agenceId = vehicule.getAgence() == null
                ? null : vehicule.getAgence().getIdAgence();
        return new VehiculeDTO(vehicule.getIdVehicule(), vehicule.getImmatriculation(),
                vehicule.getMarque(), vehicule.getModele(), vehicule.getCategorie(),
                vehicule.getTarifJournalier(), vehicule.getStatut(), agenceId);
    }

    @Override
    public Vehicule convertToEntity(VehiculeDTO vehiculeDTO) {
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(vehiculeDTO.getIdVehicule());
        vehicule.setImmatriculation(vehiculeDTO.getImmatriculation());
        vehicule.setMarque(vehiculeDTO.getMarque());
        vehicule.setModele(vehiculeDTO.getModele());
        vehicule.setCategorie(vehiculeDTO.getCategorie());
        vehicule.setTarifJournalier(vehiculeDTO.getTarifJournalier());
        vehicule.setStatut(vehiculeDTO.getStatut());
        if (vehiculeDTO.getAgenceId() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(vehiculeDTO.getAgenceId());
            vehicule.setAgence(agence);
        }
        return vehicule;
    }
}
