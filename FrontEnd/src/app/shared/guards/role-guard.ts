import { Injectable } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivate, CanActivateFn, Router } from '@angular/router';


@Injectable({
  providedIn: 'root'
})
export class RoleGuard implements CanActivate {

  constructor(private router: Router) {}

  canActivate(route: ActivatedRouteSnapshot): boolean {
    const expectedRole = route.data['role'];
    const token = localStorage.getItem('token');

    if (!token) {
      this.router.navigate(['/login']);
      return false;
    }

    try {
      const payload = JSON.parse(atob(token.split('.')[1])); // decode JWT
      const userRole = payload.role; // assuming your JWT has role field

      if (userRole === expectedRole) {
        return true;
      } else {
        alert('Access denied! You do not have permission.');
        this.router.navigate(['/login']);
        return false;
      }
    } catch (err) {
      console.error('RoleGuard error:', err);
      this.router.navigate(['/login']);
      return false;
    }
  }
}
