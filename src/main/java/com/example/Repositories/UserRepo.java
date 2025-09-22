package com.example.Repositories;

import com.example.Entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {
    
    // Check if email already exists
    boolean existsByEmail(String email);

    // Find by email
    Optional<User> findByEmail(String email);

    // Find by email + password (⚠ not secure for real apps – use hashing + Spring Security)
    Optional<User> findByEmailAndPassword(String email, String password);

    // Find users by role
    List<User> findByRole(User.Role role);

    // Search by firstName or lastName containing text
    List<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);
}