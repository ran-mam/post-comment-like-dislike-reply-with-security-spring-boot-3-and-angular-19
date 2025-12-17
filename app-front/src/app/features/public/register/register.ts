import { CommonModule, NgIf } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../../core/service/auth-service';

@Component({
  selector: 'app-register',
  imports: [ReactiveFormsModule, CommonModule,NgIf],
  templateUrl: './register.html',
  styleUrl: './register.scss'
})
export class Register implements OnInit {
  registerForm!: FormGroup;
  msgValid : any;
  errorFirstName : any;

  constructor(
    private authService: AuthService,
    private fb: FormBuilder,
  ) { }

  ngOnInit(): void {
    this.registerForm = this.fb.group({
      firstName: ['', [Validators.required]],
      lastName: ['', [Validators.required]],
      phone: [null, Validators.required],
      email: ['', [Validators.required, Validators.email]],
      password: ['', [Validators.required]],
      confirmPassword: ['', [Validators.required]],
    })
  }

  submitFrom() {
    this.authService.register(this.registerForm.value).subscribe({
      next: (res) => {
        this.msgValid = res;
        this.registerForm.reset();
      },
      error : (err) => {
        this.msgValid = err.error;
      }
    })
  }
}
