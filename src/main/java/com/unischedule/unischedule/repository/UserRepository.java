package com.unischedule.unischedule.repository;

import com.unischedule.unischedule.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);  // ДОБАВЬТЕ ЭТУ СТРОКУ
}