package com.sd.repository;

import com.sd.data.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Trouver un utilisateur par son username
    Optional<User> findByUsername(String username);

    // Vérifier si un username existe
    boolean existsByUsername(String username);

    // Vérifier si un email existe
    boolean existsByEmail(String email);
}
