package com.campus.service;

import com.campus.model.Event;
import com.campus.model.Registration;
import com.campus.model.User;
import com.campus.repository.EventRepository;
import com.campus.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class RegistrationService {

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private org.springframework.messaging.simp.SimpMessagingTemplate messagingTemplate;

    @Transactional
    public Registration registerForEvent(User student, Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        
        if (event.getAvailableTickets() <= 0) {
            throw new RuntimeException("No tickets available");
        }
        
        if (registrationRepository.existsByStudent_IdAndEvent_Id(student.getId(), eventId)) {
            throw new RuntimeException("Already registered for this event");
        }

        // Generate novelty QR token
        String qrToken = java.util.UUID.randomUUID().toString();

        Registration registration = Registration.builder()
                .student(student)
                .event(event)
                .registrationDate(LocalDateTime.now())
                .qrToken(qrToken)
                .attended(false)
                .build();

        // Update ticket count
        event.setAvailableTickets(event.getAvailableTickets() - 1);
        Event savedEvent = eventRepository.save(event);

        // Notify all clients about the ticket count change
        messagingTemplate.convertAndSend("/topic/event-updates", savedEvent);

        return registrationRepository.save(registration);
    }


    public java.util.List<Registration> getUserRegistrations(User student) {
        return registrationRepository.findByStudent_Id(student.getId());
    }

    @Transactional
    public Registration verifyTicket(String qrToken) {
        Registration registration = registrationRepository.findByQrToken(qrToken)
                .orElseThrow(() -> new RuntimeException("Invalid Ticket: Token not found"));

        if (registration.isAttended()) {
            throw new RuntimeException("Ticket Already Used");
        }

        // Update attendance status
        registration.setAttended(true);
        registration.setCheckInTime(LocalDateTime.now());
        Registration savedRegistration = registrationRepository.save(registration);

        // Notify all clients that stats have changed for this event
        messagingTemplate.convertAndSend("/topic/event-updates", savedRegistration.getEvent());

        return savedRegistration;
    }
}
