package com.campus.service;

import com.campus.model.Event;
import com.campus.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public List<Event> searchEvents(String title, String department, Event.EventType type) {
        return eventRepository.findWithFilters(title, department, type);
    }

    public Optional<Event> getEventById(Long id) {
        return eventRepository.findById(id);
    }

    public Event createEvent(Event event) {
        event.setAvailableTickets(event.getTotalTickets());
        return eventRepository.save(event);
    }

    public Event updateEvent(Long id, Event eventDetails) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
        
        // Safely calculate sold tickets with legacy data fallback
        Integer currentAvailable = event.getAvailableTickets();
        if (currentAvailable == null) {
            currentAvailable = event.getTotalTickets();
            event.setAvailableTickets(currentAvailable);
        }
        
        int soldTickets = event.getTotalTickets() - currentAvailable;
        
        Integer newTotal = eventDetails.getTotalTickets();
        if (newTotal == null) {
            throw new RuntimeException("Total tickets field is missing in request");
        }

        if (newTotal < soldTickets) {
            throw new RuntimeException("Total tickets cannot be less than sold tickets (" + soldTickets + ")");
        }

        event.setTitle(eventDetails.getTitle());
        event.setDescription(eventDetails.getDescription());
        event.setVenue(eventDetails.getVenue());
        event.setDepartment(eventDetails.getDepartment());
        event.setEventDate(eventDetails.getEventDate());
        
        // Update tickets using delta logic
        event.setTotalTickets(newTotal);
        event.setAvailableTickets(newTotal - soldTickets);
        
        event.setPrice(eventDetails.getPrice());
        event.setType(eventDetails.getType());
        
        return eventRepository.save(event);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}
