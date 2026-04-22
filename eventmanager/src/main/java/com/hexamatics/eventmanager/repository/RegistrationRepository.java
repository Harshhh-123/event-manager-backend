package com.hexamatics.eventmanager.repository;

import com.hexamatics.eventmanager.model.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, Long> {
    boolean existsByEmailAndEventId(String email, Long eventId);
}