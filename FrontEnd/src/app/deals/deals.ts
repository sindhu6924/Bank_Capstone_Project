import { Component } from '@angular/core';
import { Auth } from '../shared/services/auth';
import { Router } from '@angular/router';

@Component({
  selector: 'app-deals',
  standalone: false,
  templateUrl: './deals.html',
  styleUrl: './deals.css',
})
export class Deals {

  constructor(private auth: Auth, private router: Router) {}

  logout() {
    this.auth.logout();
    this.router.navigate(['/login']);
  }

}
