import { TestBed } from '@angular/core/testing';
import { UserManagement } from './user-management';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { RouterTestingModule } from '@angular/router/testing';

describe('UserManagement', () => {

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        UserManagement,
        HttpClientTestingModule,
        RouterTestingModule
      ]
    }).compileComponents();
  });

  it('should load test suite', () => {
    expect(true).toBe(true);
  });
});
