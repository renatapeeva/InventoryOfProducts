import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import {ActivatedRoute, Router, RouterModule} from '@angular/router';
import { ProductService, Product } from '../../services/product.service';

@Component({
  selector: 'app-product-form',
  standalone: true,
  imports: [CommonModule, FormsModule, RouterModule],
  templateUrl: './product-form.html'
})
export class ProductForm implements OnInit {

  product: Product = {
    name: '',
    price: 0,
    quantityInStock: 0,
    description: '',
    category: ''
  };

  isEditMode = false;
  productId?: number;

  constructor(
    private productService: ProductService,
    private route: ActivatedRoute,
    private router: Router
  ) {}

  ngOnInit(): void {
    this.route.paramMap.subscribe(params => {
      const id = params.get('id');

      if (id) {
        this.isEditMode = true;
        this.productId = Number(id);

        this.productService.getById(this.productId).subscribe({
          next: (data) => {
            console.log("Loaded product:", data);
            this.product = data;
          },
          error: (err) => {
            console.error("Error loading product", err);
          }
        });
      }
    });
  }


  save() {
    if (this.isEditMode && this.productId) {
      this.productService.update(this.productId, this.product)
        .subscribe(() => this.router.navigate(['/']));
    } else {
      this.productService.create(this.product)
        .subscribe(() => this.router.navigate(['/']));
    }
  }
}
