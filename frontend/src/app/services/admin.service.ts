import { Injectable, inject } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class AdminService {
  private apiUrl = 'http://localhost:8080/api/admin';
  private http = inject(HttpClient);

  verifyTicket(qrToken: string): Observable<any> {
    return this.http.patch(`${this.apiUrl}/verify-ticket/${qrToken}`, {});
  }
}
