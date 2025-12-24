import { Component } from '@angular/core';
import { Router } from '@angular/router';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

interface LoginResponse {
  token: string;
}

interface User {
  username: string;
  email: string;
  role: string;
  active: boolean;
}

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './login.html',
  styleUrls: ['./login.css']
})
export class LoginComponent {
  username = '';
  password = '';
  loading = false;

  constructor(private http: HttpClient, private router: Router) {}

  login() {
    if (!this.username || !this.password) {
      alert('Username and password are required!');
      return;
    }

    this.loading = true;

    // 1️⃣ LOGIN
    this.http.post<LoginResponse>('http://localhost:9999/api/auth/login', {
      username: this.username,
      password: this.password
    }).subscribe({
      next: (res) => {
        // Save token
         console.log('LOGIN RESPONSE:', res); 
        localStorage.setItem('token', res.token);

        // 2️⃣ GET USER DETAILS
        const headers = new HttpHeaders().set(
          'Authorization',
          `Bearer ${res.token}`
        );

        this.http.get<User>('http://localhost:9999/api/users/me', { headers })
          .subscribe({
            next: (user) => {
              if (!user.active) {
                alert('Your account is inactive');
                this.loading = false;
                return;
              }


              // 3️⃣ ROLE BASED ROUTING
        const normalizedRole = user.role.replace('ROLE_', '');
localStorage.setItem('role', normalizedRole);

if (normalizedRole === 'ADMIN') {
  this.router.navigate(['/admin/users']);
} else if (normalizedRole === 'USER') {
  this.router.navigate(['/user-dashboard']);
} else {
  alert('Unknown role');
}


              this.loading = false;
            },
            error: () => {
              alert('Failed to load user info');
              this.loading = false;
            }
          });
      },
      error: () => {
        alert('Invalid username or password');
        this.loading = false;
      }
    });
  }
  logout() {
  localStorage.clear();
  this.router.navigate(['/login']);
}

}
