package org.example.restapipractice.Repository;

import org.example.restapipractice.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    User findUserById(Long id);
    Optional<User> findUserByUserName(String username);
    Optional<User> findUserByEmailAddress(String email);
}
