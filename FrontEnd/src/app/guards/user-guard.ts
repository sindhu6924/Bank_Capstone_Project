import { inject } from '@angular/core';
import { Router, CanActivateFn } from '@angular/router';

export const userGuard: CanActivateFn = () => {
  const router = inject(Router);
  const role = localStorage.getItem('role');

  if (role === 'USER') {
    return true;
  }

  router.navigate(['/login']);
  return false;
};
