import { Component, OnInit, inject, signal, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EventService } from '../../services/event.service';
import { Event } from '../../models/event.model';
import { MatDialog, MatDialogModule } from '@angular/material/dialog';
import { FormsModule } from '@angular/forms';
import { AdminService } from '../../services/admin.service';
import { EventModalComponent } from './event-modal/event-modal.component';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, MatDialogModule, FormsModule],
  templateUrl: './admin-dashboard.html',
  styleUrl: './admin-dashboard.css'
})
export class AdminDashboardComponent implements OnInit {
  // Signals for state
  events = signal<Event[]>([]);
  qrTokenInput = '';
  verificationResult: any = null;

  // Computed signal for statistics
  stats = computed(() => {
    const evs = this.events();
    const totalRegs = evs.reduce((sum: number, e: Event) => sum + (e.totalTickets - e.availableTickets), 0);
    return {
      totalEvents: evs.length,
      totalRegistrations: totalRegs,
      activeWorkshops: evs.filter((e: Event) => e.type === 'WORKSHOP').length
    };
  });

  private eventService = inject(EventService);
  private adminService = inject(AdminService);
  private dialog = inject(MatDialog);

  ngOnInit(): void {
    this.fetchData();
  }

  fetchData() {
    this.eventService.getEvents().subscribe({
      next: (data: Event[]) => {
        this.events.set(data);
      },
      error: (err: any) => console.error('Error fetching admin data', err)
    });
  }

  verifyToken() {
    if (!this.qrTokenInput) return;

    this.adminService.verifyTicket(this.qrTokenInput).subscribe({
      next: (res: any) => {
        this.verificationResult = { success: true, ...res };
        this.qrTokenInput = '';
        this.fetchData(); // Refresh stats
      },
      error: (err: any) => {
        console.error('Verification error API response:', err);
        this.verificationResult = { 
          success: false, 
          message: err.error?.message || 'Verification failed (Server Error)' 
        };
      }
    });
  }

  clearVerification() {
    this.verificationResult = null;
  }

  deleteEvent(id: number) {
    if (confirm('Are you sure you want to delete this event? This will remove all associated registrations.')) {
      this.eventService.deleteEvent(id).subscribe({
        next: () => this.fetchData(),
        error: (err: any) => alert('Delete failed: ' + (err.error?.message || 'Unauthorized'))
      });
    }
  }

  openAddModal() {
    const dialogRef = this.dialog.open(EventModalComponent, {
      width: '1000px',
      data: null // New event
    });

    dialogRef.afterClosed().subscribe((result: any) => {
      if (result) {
        this.eventService.createEvent(result).subscribe({
          next: () => {
            this.fetchData();
            this.showAlert('Event published successfully!');
          },
          error: (err: any) => alert('Failed to create event')
        });
      }
    });
  }

  openEditModal(event: Event) {
    const dialogRef = this.dialog.open(EventModalComponent, {
      width: '1000px',
      data: { ...event } // Pass copy to avoid direct signal mutation
    });

    dialogRef.afterClosed().subscribe((result: any) => {
      if (result) {
        this.eventService.updateEvent(event.id, result).subscribe({
          next: () => {
            this.fetchData();
            this.showAlert('Event updated successfully!');
          },
          error: (err: any) => alert('Failed to update event: ' + (err.error?.message || 'Check constraints'))
        });
      }
    });
  }

  showAlert(message: string) {
    // Simple alert for now, could be a toast later
    alert(message);
  }
}
