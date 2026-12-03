package com.esprit.autoloc.Services;

import java.util.List;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.esprit.autoloc.Entities.Reservation;
import com.esprit.autoloc.dto.ReservationDTO;
import com.esprit.autoloc.exception.ResourceNotFoundException;
import com.esprit.autoloc.Repositories.IReservationRepository;

@Service
@RequiredArgsConstructor
public class ReservationServiceImpl implements IReservationService {

    private final IReservationRepository reservationRepository;
    private final ReservationMapper reservationMapper;

    @Override
    public ReservationDTO create(ReservationDTO reservationDTO) {
        Reservation reservation = reservationMapper.convertToEntity(reservationDTO);
        if (reservation.getIdReservation() != null) {
            throw new IllegalArgumentException(
                    "Un nouveau reservation ne doit pas avoir d'identifiant");
        }
        valider(reservation);
        return reservationMapper.convertToDTO(reservationRepository.save(reservation));
    }

    @Override
    public ReservationDTO findById(Long id) {
        return reservationRepository.findById(id)
                .map(reservationMapper::convertToDTO)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
    }

    @Override
    public List<ReservationDTO> findAll() {
        return reservationRepository.findAll().stream().map(reservationMapper::convertToDTO).toList();
    }

    @Override
    public List<ReservationDTO> findByDateDebutAfter(LocalDate dateDebut) {
        return reservationRepository.findByDateDebutAfter(dateDebut).stream()
                .map(reservationMapper::convertToDTO).toList();
    }

    @Override
    public ReservationDTO update(Long id, ReservationDTO reservationDTO) {
        Reservation reservation = reservationMapper.convertToEntity(reservationDTO);
        valider(reservation);
        Reservation existant = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation", id));
        existant.setDateDebut(reservation.getDateDebut());
        existant.setDateFin(reservation.getDateFin());
        existant.setStatut(reservation.getStatut());
        return reservationMapper.convertToDTO(reservationRepository.save(existant));
    }

    @Override
    public void deleteById(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation", id);
        }
        reservationRepository.deleteById(id);
    }

    private void valider(Reservation reservation) {
        if (reservation.getDateDebut() != null && reservation.getDateFin() != null
                && reservation.getDateFin().isBefore(reservation.getDateDebut())) {
            throw new IllegalArgumentException("La date de fin doit être postérieure à la date de début");
        }
    }
}
