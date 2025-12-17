import { Routes } from '@angular/router';
import { MainComponent } from './main.component';
import { Product } from './product/product';
import { ProductDetail } from './product-detail/product-detail';

export const mainRoute: Routes = [

    {
        path: '',
        component: MainComponent,
        children: [
            { path: 'list-product', component: Product },
            { path: 'product/:id', component: ProductDetail },
        ]
    }
]