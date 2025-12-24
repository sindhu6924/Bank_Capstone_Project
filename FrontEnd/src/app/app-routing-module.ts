import { Routes } from '@angular/router';
import { LoginComponent } from './login/login';
import { UserDashboard } from './user-dashboard/user-dashboard';
import { AdminDashboard } from './admin-dashboard/admin-dashboard';
import { UserManagement } from './admin/user-management/user-management';
import { authGuard } from './shared/guards/auth-guard';
import { userGuard } from './guards/user-guard';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },

  { path: 'user-dashboard', component: UserDashboard, canActivate: [userGuard] },

  {
    path: 'admin',
    component: AdminDashboard,
    canActivate: [authGuard],
    children: [
      { path: 'users', component: UserManagement }
    ]
  },

  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: '**', redirectTo: 'login' }
];
