import { HttpClient, HttpResponse } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { map } from 'rxjs';
import { environment } from '../../environment/environment';
import { Router } from '@angular/router';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private readonly http = inject(HttpClient);
  private router = inject(Router);

  register(req: any) {
    return this.http.post(`${environment.api_url}/auth/register`, req);
  }

  login(req: any) {
    return this.http.post(`${environment.api_url}/auth/login`, req, { observe: 'response' })
      .pipe(
        map((res: HttpResponse<any>) => {
          const jwt = res.body.jwt;
          if (jwt) {
            localStorage.setItem('jwt', jwt);
            localStorage.setItem('userId', res.body.userId);
            this.router.navigate(['main/list-product']);
          }
        })
      );
  }

  static token() {
    const jwt = localStorage.getItem('jwt');
    return jwt ? jwt : null;
  }
}
