package com.jefferson.security_oauth2.repository;

import com.jefferson.security_oauth2.model.User;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    Optional<User> findByProviderId(String id);
}
