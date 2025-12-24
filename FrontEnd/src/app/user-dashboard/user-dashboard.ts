import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, Validators, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Deals } from '../deals/deals';
import { Router } from '@angular/router';

@Component({
  selector: 'app-user-dashboard',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  templateUrl: './user-dashboard.html',
})
export class UserDashboard implements OnInit {
  dealForm: FormGroup;
  deals: any[] = [];
  userRole: string | null = null;

  constructor(private fb: FormBuilder,private http: HttpClient,private router: Router) {
    this.dealForm = this.fb.group({
  summary: ['', Validators.required],
  dealType: ['', Validators.required],
  sector: ['', Validators.required],
      notes: [''] ,
  stage: ['PROSPECT', Validators.required] // default stage
});

  }

  ngOnInit() {
    this.userRole = localStorage.getItem('role');
    this.loadDeals();
  }

createDeal() {
  if (this.dealForm.invalid) return;

  const token = localStorage.getItem('token') || '';
  const headers = new HttpHeaders().set('Authorization', `Bearer ${token}`);

  const payload = {
    summary: this.dealForm.value.summary,
    dealType: this.dealForm.value.dealType,
    sector: this.dealForm.value.sector,
    currentStage: this.dealForm.value.stage, // match field name
    notes: this.dealForm.value.notes 
            ? [{ text: this.dealForm.value.notes }] 
            : [] // wrap in list of Note-like object
  };

  this.http.post('http://localhost:9999/api/deals', payload, { headers })
    .subscribe({
      next: (res) => {
        alert('Deal created successfully!');
        this.dealForm.reset({ stage: 'PROSPECT' });
        this.loadDeals();
      },
      error: (err) => {
        console.error('Create Deal failed:', err);
        alert('Failed to create deal');
      }
    });
}


logout() {
    localStorage.clear();     // 🔐 remove token & role
    this.router.navigate(['/login']);
  }


  

  editDeal(deal: any) {
    console.log('Edit deal', deal);
    // Implement edit logic here
  }

  viewDetails(deal: any) {
    console.log('View details', deal);
    // Implement view details logic here
  }

 loadDeals() {
  const token = localStorage.getItem('token') || '';
  const headers = new HttpHeaders().set('Authorization', `Bearer ${token}`);

  this.http.get<any[]>('http://localhost:9999/api/deals', { headers })
    .subscribe({
      next: (res) => {
        this.deals = res;
      },
      error: (err) => {
        console.error('Failed to load deals:', err);
        alert('Failed to load deals');
      }
    });
}

}
