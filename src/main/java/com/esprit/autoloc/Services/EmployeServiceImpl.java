package com.esprit.autoloc.Services;

import java.util.List;

import com.esprit.autoloc.Entities.Agence;
import com.esprit.autoloc.Repositories.IAgenceRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.esprit.autoloc.Entities.Employe;
import com.esprit.autoloc.dto.EmployeDTO;
import com.esprit.autoloc.exception.ResourceNotFoundException;
import com.esprit.autoloc.Repositories.IEmployeRepository;

@Service
@RequiredArgsConstructor
public class EmployeServiceImpl implements IEmployeService {

    private final IEmployeRepository employeRepository;
    private final IAgenceRepository agenceRepository;
    private final EmployeMapper employeMapper;

    @Override
    public EmployeDTO create(EmployeDTO employeDTO) {
        Employe employe = employeMapper.convertToEntity(employeDTO);
        if (employe.getIdEmploye() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau employe ne doit pas avoir d'identifiant");
        }
        valider(employe);
        return employeMapper.convertToDTO(employeRepository.save(employe));
    }

    @Override
    public EmployeDTO findById(Long id) {
        return employeRepository.findById(id)
                .map(employeMapper::convertToDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
    }

    @Override
    public List<EmployeDTO> findAll() {
        return employeRepository.findAll().stream().map(employeMapper::convertToDTO).toList();
    }

    @Override
    public EmployeDTO update(Long id, EmployeDTO employeDTO) {
        Employe employe = employeMapper.convertToEntity(employeDTO);
        valider(employe);
        Employe existant = employeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", id));
        existant.setNom(employe.getNom());
        existant.setPrenom(employe.getPrenom());
        existant.setRole(employe.getRole());
        return employeMapper.convertToDTO(employeRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!employeRepository.existsById(id)) {
            throw new ResourceNotFoundException("Employe", id);
        }
        employeRepository.deleteById(id);
    }

    private void valider(Employe employe) {
        if (employe.getNom() == null || employe.getNom().isBlank()) {
            throw new IllegalArgumentException("Le nom de l'employé obligatoire");
        }

        if (employe.getPrenom() == null || employe.getPrenom().isBlank()) {
            throw new IllegalArgumentException("Le prénom de l'employé obligatoire");
        }

        if (employe.getRole() == null) {
            throw new IllegalArgumentException("Le rôle de l'employé est obligatoire");
        }
    }


    @Override
    @Transactional
    public EmployeDTO desaffecterEmploye(Long idEmploye) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", idEmploye));
        if (employe.getAgence() == null) {
            throw new IllegalArgumentException("empl n'a aucune agence");
        }
        employe.setAgence(null);
        return employeMapper.convertToDTO(employeRepository.save(employe));
    }

    @Override
    @Transactional
    public EmployeDTO affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = employeRepository.findById(idEmploye)
                .orElseThrow(() -> new ResourceNotFoundException("Employe", idEmploye));
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResourceNotFoundException("Agence", idAgence));
        if (employe.getAgence() != null) {
            throw new IllegalArgumentException(
                    "emp affecté deja!");
        }
        employe.setAgence(agence);
        return employeMapper.convertToDTO(employeRepository.save(employe));
    }
}
