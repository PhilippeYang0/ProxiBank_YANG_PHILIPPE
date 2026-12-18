package org.example.proxiBank.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.example.proxiBank.dto.ClientDTO;
import org.example.proxiBank.dto.CreateClientRequest;
import org.example.proxiBank.dto.UpdateClientRequest;
import org.example.proxiBank.entity.Client;
import org.example.proxiBank.mapper.ClientMapper;
import org.example.proxiBank.repository.ClientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientService {
    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public List<ClientDTO> getAllClient(){
        return clientRepository.findAll().stream().map(clientMapper::toDTO).toList();
    }

    public ClientDTO getClientById(Long id){
        Client client = clientRepository.findById(id).orElseThrow(RuntimeException::new);
        return clientMapper.toDTO(client);
    }

    public ClientDTO createClient(CreateClientRequest request){
        ClientDTO clientDTO = clientMapper.toDTO(request);
        Client client = clientMapper.toEntity(clientDTO);
        client = clientRepository.save(client);
        clientDTO = clientMapper.toDTO(client);
        return clientDTO;
    }

    public ClientDTO updateClient(UpdateClientRequest request, Long id){
        ClientDTO clientDTO = clientMapper.toDTO(request);
        Client newClient = clientMapper.toEntity(clientDTO);
        Client client = clientRepository.findById(id).orElseThrow(RuntimeException::new);
        newClient.setId(client.getId());
        newClient = clientRepository.save(newClient);
        return clientMapper.toDTO(newClient);
    }

    public ClientDTO deleteClient(Long id){
        Client client = clientRepository.findById(id).orElseThrow(RuntimeException::new);
        clientRepository.delete(client);
        return clientMapper.toDTO(client);
    }
}
