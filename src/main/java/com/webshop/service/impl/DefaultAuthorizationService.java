package com.webshop.service.impl;

import com.webshop.model.Client;
import com.webshop.repository.AuthorizationRepository;
import com.webshop.service.AuthorizationService;

public class DefaultAuthorizationService implements AuthorizationService {

    private final AuthorizationRepository authorizationRepository;

    public DefaultAuthorizationService(AuthorizationRepository authorizationRepository) {
        this.authorizationRepository = authorizationRepository;
    }

    @Override
    public boolean hasClient(Client client) {
        return authorizationRepository.findById(client.getId()).isPresent();
    }
}
