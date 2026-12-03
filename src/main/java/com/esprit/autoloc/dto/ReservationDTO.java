package com.esprit.autoloc.dto;

import com.esprit.autoloc.domain.StatusReservation;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReservationDTO {
    private Long idReservation;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private StatusReservation statut;
    private Long clientId;
    private Long vehiculeId;
}
