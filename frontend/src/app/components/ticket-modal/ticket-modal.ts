import { Component, Inject, OnInit, signal } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MAT_DIALOG_DATA, MatDialogRef, MatDialogModule } from '@angular/material/dialog';
import * as QRCode from 'qrcode';

@Component({
  selector: 'app-ticket-modal',
  standalone: true,
  imports: [CommonModule, MatDialogModule],
  templateUrl: './ticket-modal.html',
  styleUrl: './ticket-modal.css'
})
export class TicketModalComponent implements OnInit {
  qrCodeDataUrl = signal<string>('');

  constructor(
    public dialogRef: MatDialogRef<TicketModalComponent>,
    @Inject(MAT_DIALOG_DATA) public registration: any
  ) {}

  async ngOnInit() {
    if (this.registration && this.registration.qrToken) {
      try {
        const dataUrl = await QRCode.toDataURL(this.registration.qrToken, {
          width: 256,
          margin: 2,
          color: {
            dark: '#1a73e8', // Google Blue
            light: '#ffffff'
          }
        });
        this.qrCodeDataUrl.set(dataUrl);
      } catch (err) {
        console.error('Error generating QR code', err);
      }
    }
  }

  close(): void {
    this.dialogRef.close();
  }
}

