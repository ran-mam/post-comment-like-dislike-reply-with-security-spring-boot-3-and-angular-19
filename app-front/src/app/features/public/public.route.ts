import { Routes } from '@angular/router';
import { Login } from './login/login';
import { PublicComponent } from './public.component';
import { Register } from './register/register';


export const publicRoute: Routes = [
    {
        path: '',
        component: PublicComponent,
        children: [
            { path: 'login', component: Login },
            { path: 'register', component: Register },
        ]
    }
];
