import { Routes } from '@angular/router';
import { EventDashboardComponent } from './components/event-dashboard/event-dashboard';
import { LoginComponent } from './components/auth/login/login';
import { RegisterComponent } from './components/auth/register/register';
import { AdminDashboardComponent } from './components/admin/admin-dashboard';
import { BookingsComponent } from './components/bookings/bookings';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', component: EventDashboardComponent },
  { path: 'login', component: LoginComponent },
  { path: 'register', component: RegisterComponent },
  { path: 'admin', component: AdminDashboardComponent },
  { path: 'bookings', component: BookingsComponent },
];
