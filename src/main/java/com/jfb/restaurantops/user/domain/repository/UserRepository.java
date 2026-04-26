package com.jfb.restaurantops.user.domain.repository;

import com.jfb.restaurantops.user.domain.model.User;

import java.util.Optional;

public interface UserRepository {

    User save(User user);

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}