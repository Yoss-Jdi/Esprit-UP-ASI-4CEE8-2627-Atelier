package com.esprit.autoloc.Services;

import com.esprit.autoloc.Entities.Client;
import com.esprit.autoloc.dto.ClientDTO;

public interface ClientMapper {
    ClientDTO convertToDTO(Client client);

    Client convertToEntity(ClientDTO clientDTO);
}
