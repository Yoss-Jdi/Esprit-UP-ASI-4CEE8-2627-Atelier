package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Client;
import com.esprit.autoloc.dto.ClientDTO;
import org.springframework.stereotype.Component;

@Component
public class ClientMapperImpl implements ClientMapper {
    @Override
    public ClientDTO convertToDTO(Client client) {
        return new ClientDTO(client.getIdClient(), client.getNom(), client.getPrenom(),
                client.getEmail(), client.getTelephone(), client.getNumPermis(),
                client.getDateInscription());
    }

    @Override
    public Client convertToEntity(ClientDTO clientDTO) {
        Client client = new Client();
        client.setIdClient(clientDTO.getIdClient());
        client.setNom(clientDTO.getNom());
        client.setPrenom(clientDTO.getPrenom());
        client.setEmail(clientDTO.getEmail());
        client.setTelephone(clientDTO.getTelephone());
        client.setNumPermis(clientDTO.getNumPermis());
        client.setDateInscription(clientDTO.getDateInscription());
        return client;
    }
}
