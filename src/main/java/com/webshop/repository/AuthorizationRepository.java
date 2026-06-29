package com.webshop.repository;

import com.webshop.model.Client;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorizationRepository extends JpaRepository<Client, Long> {
    public Client findById(long id);
}
