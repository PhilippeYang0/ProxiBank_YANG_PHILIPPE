package org.example.proxiBank.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.proxiBank.dto.ClientDTO;
import org.example.proxiBank.dto.CreateClientRequest;
import org.example.proxiBank.dto.UpdateClientRequest;
import org.example.proxiBank.service.ClientService;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class ClientController {
    final ClientService clientService;

    @GetMapping("clients")
    List<ClientDTO> getAllClient(){
        return clientService.getAllClient();
    }

    @GetMapping("clients/{id}")
    ClientDTO getClient(@PathVariable Long id){
        return clientService.getClientById(id);
    }

    @PostMapping("clients")
    @ResponseStatus(HttpStatus.CREATED)
    ClientDTO createClient(@RequestBody @Valid CreateClientRequest request){
        return clientService.createClient(request);
    }

    @PatchMapping("clients/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    ClientDTO updateClient(@RequestBody @Valid UpdateClientRequest request, @PathVariable Long id){
        return clientService.updateClient(request,id);
    }

    @DeleteMapping("clients/{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    ClientDTO deleteClient(@PathVariable Long id){
        return clientService.deleteClient(id);
    }
}
