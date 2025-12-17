import { Component, OnInit } from '@angular/core';
import { ReactiveFormsModule } from '@angular/forms';
import { ActivatedRoute } from '@angular/router';
import { ProductService } from '../../../core/service/product-service';
import { CommentComponent } from '../comment/comment.component';


@Component({
  selector: 'app-product-detail',
  imports: [ReactiveFormsModule,CommentComponent],
  templateUrl: './product-detail.html',
  styleUrl: './product-detail.scss'
})
export class ProductDetail implements OnInit {
  productId : any;
  product: any;

  constructor(
    private route: ActivatedRoute,
    private productService: ProductService,
  ) { }

  ngOnInit(): void {
    this.productId = this.route.snapshot.paramMap.get('id');
    this.getProductById(this.productId);
  }

  getProductById(id: number) {
    this.productService.getProductById(id).subscribe(
      (res) => {
        this.product = res;
      }
    )
  }
}
