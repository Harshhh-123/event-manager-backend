package com.hexamatics.eventmanager.controller;

import com.hexamatics.eventmanager.model.Registration;
import com.hexamatics.eventmanager.service.RegistrationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping("/{eventId}/register")
    public ResponseEntity<Registration> register(
            @PathVariable Long eventId,
            @Valid @RequestBody Registration registration) {
        return ResponseEntity.ok(registrationService.registerForEvent(eventId, registration));
    }
}