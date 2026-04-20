export interface Event {
  id: number;
  title: string;
  description: string;
  department: string;
  venue: string;
  eventDate: string | Date;
  totalTickets: number;
  availableTickets: number;
  price: number;
  type: 'TECHNICAL' | 'CULTURAL' | 'SEMINAR' | 'WORKSHOP' | string;
}

export interface Registration {
  id?: number;
  event: Event;
  studentId: number;
  registrationDate?: string | Date;
  qrToken?: string;
  attended?: boolean;
}
