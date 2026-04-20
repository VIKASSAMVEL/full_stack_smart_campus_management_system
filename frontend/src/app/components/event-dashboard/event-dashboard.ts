import { Component, OnInit, OnDestroy, inject, signal, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EventService } from '../../services/event.service';
import { Event } from '../../models/event.model';
import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { TicketModalComponent } from '../ticket-modal/ticket-modal';
import { FormsModule } from '@angular/forms';
import { AuthService } from '../../services/auth.service';
import { Client } from '@stomp/stompjs';
import SockJS from 'sockjs-client';

@Component({
  selector: 'app-event-dashboard',
  standalone: true,
  imports: [CommonModule, MatDialogModule, FormsModule],
  templateUrl: './event-dashboard.html',
  styleUrl: './event-dashboard.css'
})
export class EventDashboardComponent implements OnInit, OnDestroy {
  // Signals for state
  private allEvents = signal<Event[]>([]);
  searchQuery = signal('');
  selectedCategory = signal('All');
  private stompClient: Client | null = null;

  // Computed signal for filtered events
  filteredEvents = computed(() => {
    let events = this.allEvents();
    
    // Filter by search query
    if (this.searchQuery()) {
      events = events.filter(e => 
        e.title.toLowerCase().includes(this.searchQuery().toLowerCase()) ||
        e.department.toLowerCase().includes(this.searchQuery().toLowerCase())
      );
    }
    
    // Filter by category
    if (this.selectedCategory() !== 'All') {
      events = events.filter(e => e.type === this.selectedCategory().toUpperCase());
    }
    
    return events;
  });

  private eventService = inject(EventService);
  private authService = inject(AuthService);
  private dialog = inject(MatDialog);

  ngOnInit(): void {
    this.fetchEvents();
    this.initWebSocket();
  }

  ngOnDestroy(): void {
    if (this.stompClient) {
      this.stompClient.deactivate();
    }
  }

  private initWebSocket() {
    this.stompClient = new Client({
      webSocketFactory: () => new SockJS('http://localhost:8080/ws'),
      onConnect: (frame) => {
        console.log('Connected to WebSocket');
        this.stompClient?.subscribe('/topic/event-updates', (message) => {
          const updatedEvent = JSON.parse(message.body);
          this.allEvents.update(events => 
            events.map(e => e.id === updatedEvent.id ? updatedEvent : e)
          );
        });
      },
      onStompError: (frame) => {
        console.error('STOMP Error:', frame.headers['message']);
      }
    });

    this.stompClient.activate();
  }

  fetchEvents() {
    this.eventService.getEvents().subscribe({
      next: (data) => this.allEvents.set(data),
      error: (err) => console.error('Error fetching events', err)
    });
  }


  setCategory(category: string) {
    this.selectedCategory.set(category);
  }

  bookNow(eventId: number) {
    if (!this.authService.isAuthenticated()) {
      alert('Please login to register for events.');
      return;
    }

    this.eventService.bookEvent(eventId).subscribe({
      next: (reg) => {
        this.dialog.open(TicketModalComponent, {
          data: reg,
          width: '450px'
        });
        this.fetchEvents(); // Refresh counts
      },
      error: (err) => alert(err.error?.message || 'Booking failed')
    });
  }
}
