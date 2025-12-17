import { Routes } from '@angular/router';
import { authGuard } from './core/guard/auth.guard';
import { noAuthGuard } from './core/guard/no-auth.guard';


export const routes: Routes = [
    {
        path: 'public', loadChildren:
            () => import('./features/public/public.route').then(m => m.publicRoute), canActivate: [noAuthGuard]
    },
    {
        path: 'main', loadChildren:
            () => import('./features/main/main.route').then(m => m.mainRoute), canActivate: [authGuard]
    },
];
