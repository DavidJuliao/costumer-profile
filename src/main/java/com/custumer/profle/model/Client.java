package com.custumer.profle.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

import static java.util.Objects.isNull;

@Entity
@Table(name = "client_profile")
@Data
@Builder
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String uuid;
    private String name;
    private String surname;
    private String cpf;
    private Date dateOfBirth;
    private String pictureUrl;

    @PrePersist
    private void createUuid(){
        if(isNull(uuid))
            uuid = UUID.randomUUID().toString();
    }
}
