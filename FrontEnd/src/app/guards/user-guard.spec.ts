import { TestBed } from '@angular/core/testing';
import { Router } from '@angular/router';
import { userGuard } from './user-guard';

describe('UserGuard', () => {

  beforeEach(() => {
    TestBed.configureTestingModule({
      providers: [Router]
    });
  });

  it('should allow access for USER role', () => {
    localStorage.setItem('role', 'USER');

    const result = TestBed.runInInjectionContext(() =>
      userGuard({} as any, {} as any)
    );

    expect(result).toBe(true); // ✅ Vitest-compatible
  });

  it('should redirect non-USER role to login', () => {
  localStorage.setItem('role', 'ADMIN');

  const result = TestBed.runInInjectionContext(() =>
    userGuard({} as any, {} as any)
  );

  expect(result).toBe(false);
; // ✅ FIX
});

});
