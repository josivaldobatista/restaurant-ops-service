package com.jfb.restaurantops.user.infrastructure.persistence;

import com.jfb.restaurantops.user.domain.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

interface UserPersistenceRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}