import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { environment } from '../../environment/environment';

@Injectable({
  providedIn: 'root'
})
export class ProductService {

  private readonly http = inject(HttpClient);

  addProduct(req: any) {
    return this.http.post(`${environment.api_url}/api/product/add`, req)
  }

  getAllProduct() {
    return this.http.get(`${environment.api_url}/api/product/all`)
  }

  getProductById(id: number) {
    return this.http.get(`${environment.api_url}/api/product/${id}`)
  }
}
