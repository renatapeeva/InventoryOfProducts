import { Routes } from '@angular/router';
import { ProductList } from './components/product-list/product-list';
import { ProductDetails } from './components/product-details/product-details';
import { ProductForm } from './components/product-form/product-form';

export const routes: Routes = [
  { path: '', component: ProductList },
  { path: 'products/new', component: ProductForm },
  { path: 'products/:id', component: ProductDetails },
  { path: 'products/edit/:id', component: ProductForm }

];
