package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Contrat;
import com.esprit.autoloc.Entities.Reservation;
import com.esprit.autoloc.dto.ContratDTO;
import org.springframework.stereotype.Component;

@Component
public class ContratMapperImpl implements ContratMapper {
    @Override
    public ContratDTO convertToDTO(Contrat contrat) {
        Long reservationId = contrat.getReservation() == null
                ? null : contrat.getReservation().getIdReservation();
        return new ContratDTO(contrat.getIdContrat(), contrat.getDateSignature(),
                contrat.getMontantTotal(), contrat.isValide(), reservationId);
    }

    @Override
    public Contrat convertToEntity(ContratDTO contratDTO) {
        Contrat contrat = new Contrat();
        contrat.setIdContrat(contratDTO.getIdContrat());
        contrat.setDateSignature(contratDTO.getDateSignature());
        contrat.setMontantTotal(contratDTO.getMontantTotal());
        contrat.setValide(contratDTO.isValide());
        if (contratDTO.getReservationId() != null) {
            Reservation reservation = new Reservation();
            reservation.setIdReservation(contratDTO.getReservationId());
            contrat.setReservation(reservation);
        }
        return contrat;
    }
}
