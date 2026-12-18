package org.example.proxiBank.dto;

import lombok.Data;

@Data
public class CreateClientRequest {
    String name;
    String firstname;
    String address;
    String postal_code;
    String city;
    String phone;
}
