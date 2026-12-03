package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Reservation;
import com.esprit.autoloc.dto.ReservationDTO;

public interface ReservationMapper {
    ReservationDTO convertToDTO(Reservation reservation);

    Reservation convertToEntity(ReservationDTO reservationDTO);
}
