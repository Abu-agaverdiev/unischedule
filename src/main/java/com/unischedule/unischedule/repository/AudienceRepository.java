package com.unischedule.unischedule.repository;

import com.unischedule.unischedule.entity.Audience;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AudienceRepository extends JpaRepository<Audience, Long> {
    Optional<Audience> findByNumber(String number);
}