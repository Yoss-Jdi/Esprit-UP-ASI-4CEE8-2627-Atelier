package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Client;
import com.esprit.autoloc.Entities.Reservation;
import com.esprit.autoloc.Entities.Vehicule;
import com.esprit.autoloc.dto.ReservationDTO;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapperImpl implements ReservationMapper {
    @Override
    public ReservationDTO convertToDTO(Reservation reservation) {
        Long clientId = reservation.getClient() == null
                ? null : reservation.getClient().getIdClient();
        Long vehiculeId = reservation.getVehicule() == null
                ? null : reservation.getVehicule().getIdVehicule();
        return new ReservationDTO(reservation.getIdReservation(), reservation.getDateDebut(),
                reservation.getDateFin(), reservation.getStatut(), clientId, vehiculeId);
    }

    @Override
    public Reservation convertToEntity(ReservationDTO reservationDTO) {
        Reservation reservation = new Reservation();
        reservation.setIdReservation(reservationDTO.getIdReservation());
        reservation.setDateDebut(reservationDTO.getDateDebut());
        reservation.setDateFin(reservationDTO.getDateFin());
        reservation.setStatut(reservationDTO.getStatut());
        if (reservationDTO.getClientId() != null) {
            Client client = new Client();
            client.setIdClient(reservationDTO.getClientId());
            reservation.setClient(client);
        }
        if (reservationDTO.getVehiculeId() != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(reservationDTO.getVehiculeId());
            reservation.setVehicule(vehicule);
        }
        return reservation;
    }
}
