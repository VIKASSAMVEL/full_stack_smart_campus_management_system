package com.campus.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Event {

    public enum EventType {
        TECHNICAL, CULTURAL, WORKSHOP, SEMINAR
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(min = 5, max = 100, message = "Title must be between 5 and 100 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(min = 10, max = 1000, message = "Description must be at least 10 characters")
    private String description;

    @NotBlank(message = "Venue is required")
    private String venue;

    @NotBlank(message = "Department is required")
    private String department;

    @NotNull(message = "Event date is required")
    private LocalDateTime eventDate;

    @NotNull(message = "Total tickets are required")
    @Min(value = 1, message = "Total tickets must be at least 1")
    private Integer totalTickets;

    private Integer availableTickets;

    @NotNull(message = "Price is required")
    @Min(value = 0, message = "Price cannot be negative")
    private Double price;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Event type is required")
    private EventType type;

    // Standard Getters/Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getVenue() { return venue; }
    public void setVenue(String venue) { this.venue = venue; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public LocalDateTime getEventDate() { return eventDate; }
    public void setEventDate(LocalDateTime eventDate) { this.eventDate = eventDate; }
    public Integer getTotalTickets() { return totalTickets; }
    public void setTotalTickets(Integer totalTickets) { this.totalTickets = totalTickets; }
    public Integer getAvailableTickets() { return availableTickets; }
    public void setAvailableTickets(Integer availableTickets) { this.availableTickets = availableTickets; }
    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }
    public EventType getType() { return type; }
    public void setType(EventType type) { this.type = type; }

    // Manual Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private Event event = new Event();
        public Builder title(String t) { event.setTitle(t); return this; }
        public Builder description(String d) { event.setDescription(d); return this; }
        public Builder venue(String v) { event.setVenue(v); return this; }
        public Builder department(String dep) { event.setDepartment(dep); return this; }
        public Builder date(LocalDateTime d) { event.setEventDate(d); return this; }
        public Builder tickets(Integer t) { event.setTotalTickets(t); event.setAvailableTickets(t); return this; }
        public Builder price(Double p) { event.setPrice(p); return this; }
        public Builder type(EventType t) { event.setType(t); return this; }
        public Event build() { return event; }
    }
}
