package org.example.proxiBank.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.util.Date;

@Data
@Entity
public class Agency {
    @Id
    @GeneratedValue
    Long id;
    @Column(unique = true)
    String id_number;
    Date created_at;
}
