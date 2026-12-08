package tn.esprit.autoloc.domain.service;

import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.dto.ClientRequestDto;
import tn.esprit.autoloc.dto.ClientResponseDto;

import java.util.List;

public interface IClientService {
    ClientResponseDto ajouterClient(ClientRequestDto clientRequestDto);
    Client modifierClient(Client client);
    List<ClientResponseDto> consulterClients();
    ClientResponseDto consulterClientById(Long idClient);
    void supprimerClientById(Long idClient);
}
