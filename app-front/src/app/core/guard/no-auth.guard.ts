import { inject } from '@angular/core';
import { CanActivateFn, Router } from '@angular/router';
import { AuthService } from '../service/auth-service';

export const noAuthGuard: CanActivateFn = (route, state) => {
  const router = inject(Router);
  if(AuthService.token()) {
      router.navigate(['main/list-product']);
      return false;
    }
  return true;
};
