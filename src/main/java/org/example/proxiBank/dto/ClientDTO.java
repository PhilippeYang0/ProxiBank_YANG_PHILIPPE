package org.example.proxiBank.dto;

import lombok.Data;
import org.example.proxiBank.entity.Agency;

@Data
public class ClientDTO {
    Long id;
    String name;
    String firstname;
    String address;
    String postal_code;
    String city;
    String phone;
}
