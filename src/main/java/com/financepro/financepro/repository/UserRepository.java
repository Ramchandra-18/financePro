package com.financepro.financepro.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.financepro.financepro.entity.User;
import com.financepro.financepro.enums.UserStatus;

public interface UserRepository
        extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);
    List<User> findByStatus(UserStatus status);
}