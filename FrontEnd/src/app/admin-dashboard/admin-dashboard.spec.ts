import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AdminDashboard } from './admin-dashboard';
import { ReactiveFormsModule, FormsModule } from '@angular/forms';
import { HttpClientTestingModule } from '@angular/common/http/testing';
import { RouterTestingModule } from '@angular/router/testing';

describe('AdminDashboard', () => {
  let component: AdminDashboard;
  let fixture: ComponentFixture<AdminDashboard>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [
        AdminDashboard,         // standalone component
        ReactiveFormsModule,    // for forms
        FormsModule,
        HttpClientTestingModule, 
        RouterTestingModule
      ]
    }).compileComponents();

    fixture = TestBed.createComponent(AdminDashboard);
    component = fixture.componentInstance;

    // initialize the userForm to prevent errors
    component.userForm = component['fb'].group({
      username: [''],
      email: [''],
      password: [''],
      role: ['USER'],
      active: [true]
    });

    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
