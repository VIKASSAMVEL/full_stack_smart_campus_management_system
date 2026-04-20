package com.campus.controller;

import com.campus.model.Registration;
import com.campus.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    @Autowired
    private com.campus.service.RegistrationService registrationService;

    @PatchMapping("/verify-ticket/{qrToken}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> verifyTicket(@PathVariable String qrToken) {
        try {
            System.out.println("Processing stable ticket verification for token: " + qrToken);
            Registration registration = registrationService.verifyTicket(qrToken);

            return ResponseEntity.ok(Map.of(
                "message", "Success: Student Checked In",
                "studentName", registration.getStudent().getName(),
                "eventName", registration.getEvent().getTitle(),
                "time", registration.getCheckInTime()
            ));
        } catch (RuntimeException e) {
            String message = e.getMessage();
            int status = message.contains("Token not found") ? 404 : 400;
            return ResponseEntity.status(status).body(Map.of("message", message));
        }
    }
}
