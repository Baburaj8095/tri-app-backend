package com.demoapp.server.repository;

import com.demoapp.server.domain.User;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
    Optional<User> findByPhone(String phone);
    long countByRole(String role);
    List<User> findAllByRoleIn(List<String> roles);
}