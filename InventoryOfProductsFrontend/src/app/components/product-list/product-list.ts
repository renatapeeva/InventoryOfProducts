import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ProductService, Product } from '../../services/product.service'
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-product-list',
  standalone: true,
  imports: [CommonModule, RouterModule],
  templateUrl: './product-list.html',
  styleUrls: ['./product-list.css']
})
export class ProductList implements OnInit {

  products: Product[] = [];
  loading = false;
  error = '';

  constructor(private productService: ProductService) {}

  ngOnInit(): void {
    this.loadProducts();
  }
  loadProducts() {
    this.loading = true;

    this.productService.getAll().subscribe(data => {
      console.log("BACKEND RESPONSE:", data);

      this.products = data;

      this.loading = false;

      console.log("Products length:", this.products.length);
      console.log("Loading:", this.loading);
    });
  }

  deleteProduct(id: number) {
    if (confirm("Are you sure you want to delete this product?")) {
      this.productService.delete(id).subscribe(() => {
        this.loadProducts();
      });
    }
  }

}
