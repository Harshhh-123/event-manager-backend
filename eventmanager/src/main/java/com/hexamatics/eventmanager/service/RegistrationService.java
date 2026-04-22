package com.hexamatics.eventmanager.service;

import com.hexamatics.eventmanager.model.Event;
import com.hexamatics.eventmanager.model.Registration;
import com.hexamatics.eventmanager.repository.RegistrationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventService eventService;

    public Registration registerForEvent(Long eventId, Registration registration) {
        if (registrationRepository.existsByEmailAndEventId(registration.getEmail(), eventId)) {
            throw new RuntimeException("Email already registered for this event");
        }
        Event event = eventService.getEventById(eventId);
        registration.setEvent(event);
        return registrationRepository.save(registration);
    }
}