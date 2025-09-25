package com.example.spendsavvy.repository;

import com.example.spendsavvy.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {
    // Spring Data JPA automatically creates the query from the method name
    Optional<User> findByEmail(String email);
}