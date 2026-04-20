package com.campus.service;

import com.campus.model.Event;
import com.campus.model.User;
import com.campus.repository.EventRepository;
import com.campus.repository.UserRepository;
import com.campus.repository.RegistrationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final org.slf4j.Logger logger = org.slf4j.LoggerFactory.getLogger(DataSeeder.class);

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RegistrationRepository registrationRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        User adminUser = null;
        User studentUser = null;
        
        if (userRepository.count() == 0) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@campus.com");
            admin.setRole(User.Role.ADMIN);
            admin.setName("Admin User");
            adminUser = userRepository.save(admin);

            User student = new User();
            student.setUsername("student");
            student.setPassword(passwordEncoder.encode("student123"));
            student.setEmail("student@campus.com");
            student.setRole(User.Role.STUDENT);
            student.setName("Vikas Student");
            studentUser = userRepository.save(student);
        } else {
            adminUser = userRepository.findByUsername("admin").orElse(null);
            studentUser = userRepository.findByUsername("student").orElse(null);
        }

        if (eventRepository.count() == 0) {
            Event e1 = Event.builder().title("Annual Tech Symposium 2026").description("Biggest tech event on campus! Guest speakers from Google.").venue("Main Auditorium").department("CS").date(LocalDateTime.now().plusDays(10)).tickets(500).price(0.0).type(Event.EventType.TECHNICAL).build();
            Event e2 = Event.builder().title("Campus Cultural Night").description("Music, dance, and celebration!").venue("OAT").department("Arts").date(LocalDateTime.now().plusDays(15)).tickets(1000).price(100.0).type(Event.EventType.CULTURAL).build();
            Event e3 = Event.builder().title("Cloud Computing Workshop").description("Hands-on AWS and Azure!").venue("Lab 101").department("IT").date(LocalDateTime.now().plusDays(5)).tickets(50).price(250.0).type(Event.EventType.WORKSHOP).build();
            
            eventRepository.save(e1);
            eventRepository.save(e2);
            eventRepository.save(e3);
        }

        // Always ensure at least some registrations exist for the student to verify the UI
        if (studentUser != null && registrationRepository.findByStudent_Id(studentUser.getId()).isEmpty()) {
            Event sampleEvent = eventRepository.findAll().stream().findFirst().orElse(null);
            if (sampleEvent != null) {
                com.campus.model.Registration r1 = new com.campus.model.Registration();
                r1.setEvent(sampleEvent);
                r1.setStudent(studentUser);
                r1.setRegistrationDate(LocalDateTime.now());
                r1.setQrToken(java.util.UUID.randomUUID().toString());
                registrationRepository.save(r1);
                
                logger.info("Successfully seeded 1 sample registration for student: {}", studentUser.getUsername());
            }
        }
    }
}
