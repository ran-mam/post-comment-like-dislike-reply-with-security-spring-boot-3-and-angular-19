import { Component, inject, OnInit } from '@angular/core';
import { NavigationEnd, Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/service/auth-service';

@Component({
  selector: 'app-header',
  imports: [RouterLink],
  templateUrl: './header.html',
  styleUrl: './header.scss'
})
export class Header implements OnInit {
  isLogged !: boolean;

  router = inject(Router)

  ngOnInit(): void {
    this.router.events.subscribe(event => {
      if (event instanceof NavigationEnd) {
        this.isLogged = AuthService.token() ? true : false;
      }
    })
  }

  logout() {
    localStorage.removeItem('jwt');
    localStorage.removeItem('userId')
    this.router.navigateByUrl('public/login');
  }
}
