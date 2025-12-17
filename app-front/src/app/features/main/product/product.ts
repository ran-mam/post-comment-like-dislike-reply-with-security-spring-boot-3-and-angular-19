import { CurrencyPipe, NgIf } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormsModule, NgForm } from '@angular/forms';
import { RouterLink } from '@angular/router';
import { ProductService } from '../../../core/service/product-service';

@Component({
  selector: 'app-product',
  imports: [RouterLink, FormsModule, CurrencyPipe],
  templateUrl: './product.html',
  styleUrl: './product.scss'
})
export class Product {
  product: any = {};
  products: any;
  productService = inject(ProductService);
  loadingProduct !: boolean;

  ngOnInit(): void {
    this.getAllProduct()
  }

  onSubmit(productForm: NgForm): void {
    this.productService.addProduct(this.product).subscribe({
      next: (res) => {
        this.getAllProduct()
        productForm.resetForm();
        this.product = {};
      },
      error : (err) => console.log(err)
    });

  }

  getAllProduct() {
    this.loadingProduct = true;
    this.productService.getAllProduct().subscribe({
      next: (res) => {
        this.products = res;
        this.loadingProduct = false;
      },
      error: (err) => {
        console.log(err)
        this.loadingProduct = false
      }
    })
  }
}
