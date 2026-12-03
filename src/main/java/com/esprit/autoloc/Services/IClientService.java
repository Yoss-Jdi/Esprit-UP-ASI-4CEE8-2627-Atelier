package com.esprit.autoloc.Services;

import java.util.List;
import com.esprit.autoloc.dto.ClientDTO;

public interface IClientService {

    ClientDTO create(ClientDTO clientDTO);

    ClientDTO findById(Long id);

    List<ClientDTO> findAll();

    ClientDTO update(Long id, ClientDTO clientDTO);

    void deleteById(Long id);
}
