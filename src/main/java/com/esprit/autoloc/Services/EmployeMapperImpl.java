package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Agence;
import com.esprit.autoloc.Entities.Employe;
import com.esprit.autoloc.dto.EmployeDTO;
import org.springframework.stereotype.Component;

@Component
public class EmployeMapperImpl implements EmployeMapper {
    @Override
    public EmployeDTO convertToDTO(Employe employe) {
        Long agenceId = employe.getAgence() == null ? null : employe.getAgence().getIdAgence();
        return new EmployeDTO(employe.getIdEmploye(), employe.getNom(), employe.getPrenom(),
                employe.getRole(), agenceId);
    }

    @Override
    public Employe convertToEntity(EmployeDTO employeDTO) {
        Employe employe = new Employe();
        employe.setIdEmploye(employeDTO.getIdEmploye());
        employe.setNom(employeDTO.getNom());
        employe.setPrenom(employeDTO.getPrenom());
        employe.setRole(employeDTO.getRole());
        if (employeDTO.getAgenceId() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(employeDTO.getAgenceId());
            employe.setAgence(agence);
        }
        return employe;
    }
}
