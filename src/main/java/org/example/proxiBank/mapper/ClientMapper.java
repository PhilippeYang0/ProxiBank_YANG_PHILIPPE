package org.example.proxiBank.mapper;

import org.example.proxiBank.dto.ClientDTO;
import org.example.proxiBank.dto.CreateClientRequest;
import org.example.proxiBank.dto.UpdateClientRequest;
import org.example.proxiBank.entity.Client;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ClientMapper {
    ClientDTO toDTO(Client client);
    ClientDTO toDTO(CreateClientRequest request);
    ClientDTO toDTO(UpdateClientRequest request);
    @Mapping(target = "id", ignore = true)
    Client toEntity(ClientDTO dto);
}
