import { TestBed } from '@angular/core/testing';
import { CanActivateFn } from '@angular/router';
import { Auth } from '../services/auth';


describe('AuthGuard', () => {
  let guard: Auth;


  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [Auth] // provide it
    });
    guard = TestBed.inject(Auth);
  });

  it('should be created', () => {
    expect(guard).toBeTruthy();
  });
});
