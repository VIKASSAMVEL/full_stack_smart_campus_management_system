import { Component, Inject, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import { Event } from '../../../models/event.model';

@Component({
  selector: 'app-event-modal',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, MatDialogModule],
  templateUrl: './event-modal.component.html',
  styleUrl: './event-modal.component.css'
})
export class EventModalComponent implements OnInit {
  private fb = inject(FormBuilder);
  private dialogRef = inject(MatDialogRef<EventModalComponent>);
  
  eventForm!: FormGroup;
  isEdit = false;
  
  eventTypes = ['TECHNICAL', 'CULTURAL', 'WORKSHOP', 'SEMINAR'];
  departments = ['Computer Science', 'Information Technology', 'Management', 'Arts', 'General', 'Science'];

  constructor(@Inject(MAT_DIALOG_DATA) public data: Event | null) {
    this.isEdit = !!data;
  }

  ngOnInit(): void {
    this.eventForm = this.fb.group({
      title: [this.data?.title || '', [Validators.required, Validators.minLength(5)]],
      description: [this.data?.description || '', [Validators.required, Validators.minLength(10)]],
      venue: [this.data?.venue || '', Validators.required],
      department: [this.data?.department || 'General', Validators.required],
      eventDate: [this.data?.eventDate ? this.formatDate(this.data.eventDate) : '', Validators.required],
      totalTickets: [this.data?.totalTickets || 100, [Validators.required, Validators.min(1)]],
      price: [this.data?.price || 0, [Validators.required, Validators.min(0)]],
      type: [this.data?.type || 'TECHNICAL', Validators.required]
    });
  }

  private formatDate(date: any): string {
    const d = new Date(date);
    return d.toISOString().slice(0, 16); // Format for datetime-local input
  }

  onSubmit() {
    if (this.eventForm.valid) {
      this.dialogRef.close(this.eventForm.value);
    }
  }

  onCancel() {
    this.dialogRef.close();
  }

  // Getters for preview
  get previewData() {
    return this.eventForm.value;
  }
}
