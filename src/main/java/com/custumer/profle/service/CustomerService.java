package com.custumer.profle.service;


import com.custumer.profle.model.Client;
import com.custumer.profle.model.dto.ClientDto;
import com.custumer.profle.repository.ClientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

import static org.springframework.beans.BeanUtils.copyProperties;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final ClientRepository repository;
    private final S3Service s3Service;

    public Client create(ClientDto client, MultipartFile picture) throws IOException {
        String pictureUrl = s3Service.uploadFile(picture);

        var clientPersist = Client.builder()
                .pictureUrl(pictureUrl)
                .build();
        copyProperties(client, clientPersist,"pictureUrl");
        return repository.save(clientPersist);
    }

    public List<Client> listAll() {
        return repository.findAll();
    }
}
