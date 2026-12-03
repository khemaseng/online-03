package kh.edu.istad.springrestapi.repository;

import kh.edu.istad.springrestapi.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<User, UUID> {

    Optional<User> findByUsername(String username);

    Optional<User> findByUsernameAndIsActive(String username, Boolean isActive);
}