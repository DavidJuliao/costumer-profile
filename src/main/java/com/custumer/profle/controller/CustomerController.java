package com.custumer.profle.controller;

import com.custumer.profle.model.Client;
import com.custumer.profle.model.dto.ClientDto;
import com.custumer.profle.service.CustomerService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    @PostMapping(consumes = "multipart/form-data")
    @Operation(
            summary = "Cria um novo cliente com foto",
            description = "Cria um novo cliente enviando os dados em JSON e uma foto separadamente."
    )
    public Client createCustomer(
            @Parameter(description = "Dados do cliente em JSON")
            @RequestPart("client") @Valid ClientDto client,

            @Parameter(description = "Foto do cliente", schema = @Schema(type = "string", format = "binary"))
            @RequestPart(value = "picture", required = false) MultipartFile picture
    ) throws IOException {
        return service.create(client, picture);
    }


    @GetMapping
    public List<Client> listCustomers() {
        return service.listAll();
    }
}
