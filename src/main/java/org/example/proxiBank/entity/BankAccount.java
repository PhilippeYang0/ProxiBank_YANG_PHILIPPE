package org.example.proxiBank.entity;


import jakarta.persistence.*;
import lombok.Data;
import org.springframework.boot.autoconfigure.web.WebProperties;

import java.util.Date;

@Data
@Entity
public class BankAccount {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    @Column(unique = true)
    String id_number;
    Date created_at;
    @ManyToOne
    @JoinColumn(name = "client_id")
    Client client;
    Long amount;
}
// J'implemente seulement le compte bancaire courrant. Je n'ai plus le temps pour faire le compte d'epargne.