package com.portafolio.portafolio_backen.repository;

import com.portafolio.portafolio_backen.model.User;

import java.util.Optional;

public interface IUserRepository {
    Optional<User> findByUsername(String username);
}
