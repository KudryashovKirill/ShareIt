package com.example.shareIt.repository;

import com.example.shareIt.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepositoryJpa extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
}
