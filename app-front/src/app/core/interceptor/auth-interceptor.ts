import { HttpHeaders, HttpInterceptorFn } from '@angular/common/http';
import { AuthService } from '../service/auth-service';

export const authInterceptor: HttpInterceptorFn = (req, next) => {
  const token = AuthService.token();
  if(token) {
    const authReq = req.clone({
      headers : new HttpHeaders({
        Authorization : `Bearer ${token}`
      })
    });
    return next(authReq);
  }
  return next(req);
};
