package com.foodo.backend.repository;

import com.foodo.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository  extends JpaRepository<User,Long> {
    Optional<User>findByEmail(String email);
    Optional<User>findByNumber(String number);
    Boolean existsByEmail(String email);
    Boolean existsByNumber(String number);
}
