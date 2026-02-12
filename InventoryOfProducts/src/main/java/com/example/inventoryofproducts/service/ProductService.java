package com.example.inventoryofproducts.service;

import com.example.inventoryofproducts.model.DTO.ProductDTO;
import com.example.inventoryofproducts.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface ProductService {

    List<Product> getAllProducts();

    Page<Product> getProducts(Pageable pageable);

    Product getProductById(Long id);

    Product createProduct(Product product);

    Product updateProduct(Long id, ProductDTO product);

    void deleteProduct(Long id);

    List<Product> findAllByName(String name);

    List<Product> searchProducts(String name, String category);
}
