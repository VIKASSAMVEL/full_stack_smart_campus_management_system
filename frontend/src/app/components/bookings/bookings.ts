import { Component, OnInit, inject, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { EventService } from '../../services/event.service';
import { Registration } from '../../models/event.model';
import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { TicketModalComponent } from '../ticket-modal/ticket-modal';

@Component({
  selector: 'app-bookings',
  standalone: true,
  imports: [CommonModule, MatDialogModule, RouterLink],
  templateUrl: './bookings.html',
  styleUrl: './bookings.css'
})
export class BookingsComponent implements OnInit {
  // Signals for state
  bookings = signal<Registration[]>([]);
  
  private eventService = inject(EventService);
  private dialog = inject(MatDialog);

  ngOnInit(): void {
    this.fetchBookings();
  }

  fetchBookings() {
    this.eventService.getMyBookings().subscribe({
      next: (data: Registration[]) => this.bookings.set(data),
      error: (err: any) => console.error('Error fetching bookings', err)
    });
  }

  viewTicket(booking: Registration) {
    this.dialog.open(TicketModalComponent, {
      data: booking,
      width: '450px'
    });
  }
}
