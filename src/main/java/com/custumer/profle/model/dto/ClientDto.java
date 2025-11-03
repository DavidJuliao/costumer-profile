package com.custumer.profle.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.hibernate.validator.constraints.br.CPF;

import java.util.Date;

public record ClientDto( String uuid,
                         @NotBlank String name,
                         @NotBlank String surname,
                         @CPF String cpf,
                         @NotNull Date dateOfBirth){
}
