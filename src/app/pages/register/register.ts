import { Component } from '@angular/core';
import { RegistrationRequest } from '../../services/models';
import { Router } from '@angular/router';
import { AuthenticationService } from '../../services/services';

@Component({
  selector: 'app-register',
  standalone: false,
  templateUrl: './register.html',
  styleUrl: './register.scss'
})
export class Register {

  registerRequest: RegistrationRequest = { email: '', firstname: '', lastname: '', password: '' };
  errorMsg: Array<string> = [];

  constructor(private router: Router, private authService: AuthenticationService) { }

  register() { 
    this.errorMsg = [];
    this.authService.register({
      body:this.registerRequest
    }).subscribe({
      next: () => {
          this.router.navigate(['activate-account']);
        },
        error: (err) => {
          this.errorMsg = err.error.validationErrors;
        }
    });
  }

  login() {
    this.router.navigate(['login']);
  }
}
