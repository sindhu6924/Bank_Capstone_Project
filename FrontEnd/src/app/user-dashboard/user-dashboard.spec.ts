import { ComponentFixture, TestBed } from '@angular/core/testing';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { UserDashboard } from './user-dashboard';

describe('UserDashboard', () => {
  let component: UserDashboard;
  let fixture: ComponentFixture<UserDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        UserDashboard,           // standalone component
        HttpClientTestingModule  // 🔑 REQUIRED
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(UserDashboard);
    component = fixture.componentInstance;
    fixture.detectChanges(); // 🔑 IMPORTANT
  });

  it('should create the dashboard', () => {
    expect(component).toBeTruthy();
  });
});
