import { CommonModule } from '@angular/common';
import { HttpClient } from '@angular/common/http';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule,FormsModule,RouterOutlet],
  templateUrl: './admin-dashboard.html',
  styleUrls: ['./admin-dashboard.css'],
})
export class AdminDashboard implements OnInit {

  userForm: FormGroup;
  users: any[] = [];
  deals: any[] = [];

  constructor(
    private fb: FormBuilder,
    private http: HttpClient,
    private router: Router
  ) {
    this.userForm = this.fb.group({
      username: ['', Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: ['', Validators.required],
      role: ['USER', Validators.required],
      active: [true]
    });
  }

  ngOnInit() {
    this.loadUsers();
    this.loadDeals();
  }

  createUser() {
    const token = localStorage.getItem('token');

    this.http.post('http://localhost:9999/api/admin/users',
      this.userForm.value,
      { headers: { Authorization: `Bearer ${token}` } }
    ).subscribe({
      next: () => {
        alert('User created');
        this.userForm.reset({ role: 'USER', active: true });
        this.loadUsers();
      },
      error: err => console.error(err)
    });
  }

  loadUsers() {
    console.log('loadUsers() CALLED');
    const token = localStorage.getItem('token');

    this.http.get<any[]>('http://localhost:9999/api/admin/users', {
      headers: { Authorization: `Bearer ${token}` }
    }).subscribe({
      next: res => this.users = res,
      error: err => console.error(err)
    });
  }

loadDeals() {
  const token = localStorage.getItem('token');
  if (!token) return;

  this.http.get<any[]>('http://localhost:9999/api/deals', {
    headers: { Authorization: `Bearer ${token}` }
  }).subscribe({
    next: res => {
      this.deals = res.map(d => ({
        ...d,
        id: d.id || d._id, // ensure we have 'id' for PATCH
        currentStage: d.currentStage || 'PROSPECT'
      }));
    },
    error: err => console.error('Failed to fetch deals', err)
  });
}

changeStage(deal: any, stage: string) {
  const token = localStorage.getItem('token');
  if (!token) return;

  this.http.patch(
    `http://localhost:9999/api/deals/${deal.id}/stage`,
    { stage },
    { headers: { Authorization: `Bearer ${token}` } }
  ).subscribe({
    next: () => {
      deal.currentStage = stage;
      alert(`Stage updated to ${stage}`);
    },
    error: err => {
      console.error('Stage update failed', err);
      alert('Failed to update stage');
    }
  });
}

deleteDeal(dealId: string) {
  const token = localStorage.getItem('token');
  if (!token) return;

  if (!confirm('Are you sure you want to delete this deal?')) return;

  this.http.delete(`http://localhost:9999/api/deals/${dealId}`, {
    headers: { Authorization: `Bearer ${token}` },
    observe: 'response'
  }).subscribe({
    next: res => {
      console.log('Delete response:', res);
      this.deals = this.deals.filter(d => d.id !== dealId);
      alert('Deal deleted successfully');
    },
    error: err => {
      console.error('Failed to delete deal', err);
      alert(`Failed to delete deal: ${err.status} ${err.statusText}`);
    }
  });
}

 logout() {
    localStorage.clear();     // remove token & role
    this.router.navigate(['/login']);
  }



 
}
