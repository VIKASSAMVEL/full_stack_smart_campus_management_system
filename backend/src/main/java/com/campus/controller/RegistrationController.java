package com.campus.controller;

import com.campus.model.Registration;
import com.campus.model.User;
import com.campus.service.RegistrationService;
import com.campus.repository.EventRepository;
import com.campus.repository.UserRepository;
import com.campus.repository.RegistrationRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import java.util.List;

import java.util.Map;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private static final Logger logger = LoggerFactory.getLogger(RegistrationController.class);

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/{eventId}/register")
    public ResponseEntity<?> register(@PathVariable Long eventId, @AuthenticationPrincipal User user) {
        try {
            Registration reg = registrationService.registerForEvent(user, eventId);
            return ResponseEntity.ok(reg);
        } catch (Exception e) {
            logger.error("Registration failed for user {} on event {}: {}", user.getUsername(), eventId, e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("message", e.getMessage()));
        }
    }


    @GetMapping("/my-bookings")
    public ResponseEntity<?> getMyBookings(@AuthenticationPrincipal User user) {
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("message", "User not authenticated"));
        }
        
        logger.info("Fetching registrations for user ID: {}", user.getId());
        
        try {
            List<Registration> registrations = registrationService.getUserRegistrations(user);
            logger.info("Successfully fetched {} registrations for user ID: {}", registrations.size(), user.getId());
            return ResponseEntity.ok(registrations);
        } catch (Exception e) {
            logger.error("Error fetching bookings for user ID: {}: {}", user.getId(), e.getMessage());
            return ResponseEntity.status(500).body(Map.of("error", "Internal Server Error", "message", e.getMessage()));
        }
    }
}
