package org.zadints.zadintsapi.model.repository;

import org.zadints.zadintsapi.model.entitie.Cliente;

import java.util.Optional;

public interface UserRepository {
    Optional<Cliente> findByEmail(String email);
}
