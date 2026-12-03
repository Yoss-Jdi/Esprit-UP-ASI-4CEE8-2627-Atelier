package com.esprit.autoloc.Services;

import java.util.List;
import java.time.LocalDate;
import com.esprit.autoloc.dto.ReservationDTO;

public interface IReservationService {

    ReservationDTO create(ReservationDTO reservationDTO);

    ReservationDTO findById(Long id);

    List<ReservationDTO> findAll();

    List<ReservationDTO> findByDateDebutAfter(LocalDate dateDebut);

    ReservationDTO update(Long id, ReservationDTO reservationDTO);

    void deleteById(Long id);
}
