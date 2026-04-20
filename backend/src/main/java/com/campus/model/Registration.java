package com.campus.model;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "registrations")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Registration {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User student;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime registrationDate;
    
    @Column(unique = true)
    private String qrToken; 
    
    private boolean attended;
    private LocalDateTime checkInTime;

    @JsonProperty("studentId")
    public Long getStudentId() {
        return student != null ? student.getId() : null;
    }

    public Registration() {}

    public Registration(Long id, User student, Event event, LocalDateTime registrationDate, String qrToken, boolean attended, LocalDateTime checkInTime) {
        this.id = id;
        this.student = student;
        this.event = event;
        this.registrationDate = registrationDate;
        this.qrToken = qrToken;
        this.attended = attended;
        this.checkInTime = checkInTime;
    }

    public static RegistrationBuilder builder() {
        return new RegistrationBuilder();
    }

    public static class RegistrationBuilder {
        private Long id;
        private User student;
        private Event event;
        private LocalDateTime registrationDate;
        private String qrToken;
        private boolean attended;
        private LocalDateTime checkInTime;

        public RegistrationBuilder id(Long id) { this.id = id; return this; }
        public RegistrationBuilder student(User student) { this.student = student; return this; }
        public RegistrationBuilder event(Event event) { this.event = event; return this; }
        public RegistrationBuilder registrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; return this; }
        public RegistrationBuilder qrToken(String qrToken) { this.qrToken = qrToken; return this; }
        public RegistrationBuilder attended(boolean attended) { this.attended = attended; return this; }
        public RegistrationBuilder checkInTime(LocalDateTime checkInTime) { this.checkInTime = checkInTime; return this; }
        public Registration build() { return new Registration(id, student, event, registrationDate, qrToken, attended, checkInTime); }
    }


    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public User getStudent() { return student; }
    public void setStudent(User student) { this.student = student; }
    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
    public String getQrToken() { return qrToken; }
    public void setQrToken(String qrToken) { this.qrToken = qrToken; }
    public boolean isAttended() { return attended; }
    public void setAttended(boolean attended) { this.attended = attended; }
    public LocalDateTime getCheckInTime() { return checkInTime; }
    public void setCheckInTime(LocalDateTime checkInTime) { this.checkInTime = checkInTime; }
}

