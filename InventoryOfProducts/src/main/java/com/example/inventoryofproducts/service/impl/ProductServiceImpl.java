package com.example.inventoryofproducts.service.impl;

import com.example.inventoryofproducts.model.DTO.ProductDTO;
import com.example.inventoryofproducts.model.exceptions.InvalidProductIdException;
import com.example.inventoryofproducts.model.Product;
import com.example.inventoryofproducts.repository.ProductRepository;
import com.example.inventoryofproducts.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    @Override
    public Page<Product> getProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    @Override
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(InvalidProductIdException::new);
    }

    @Override
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    @Override
    public Product updateProduct(Long id, ProductDTO dto) {
        Product existingProduct = productRepository.findById(id)
                .orElseThrow(InvalidProductIdException::new);
        if (dto.getName() != null && !dto.getName().isBlank()) {
            existingProduct.setName(dto.getName());
        }
        if (dto.getDescription() != null) {
            existingProduct.setDescription(dto.getDescription());
        }
        if (dto.getPrice() != null) {
            existingProduct.setPrice(dto.getPrice());
        }
        if (dto.getQuantityInStock() != null) {
            existingProduct.setQuantityInStock(dto.getQuantityInStock());
        }
        if (dto.getCategory() != null) {
            existingProduct.setCategory(dto.getCategory());
        }
        return productRepository.save(existingProduct);
    }

    @Override
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new InvalidProductIdException();
        }
        productRepository.deleteById(id);
    }

    @Override
    public List<Product> findAllByName(String name) {
        if (name == null || name.isEmpty()) {
            return getAllProducts();
        } else {
            return productRepository.findAllByNameLikeIgnoreCase("%" + name + "%");
        }
    }

    @Override
    public List<Product> searchProducts(String name, String category) {
        if (name != null && category != null) {
            return productRepository.findByNameContainingIgnoreCaseAndCategoryIgnoreCase(name, category);
        } else if (name != null) {
            return productRepository.findByNameContainingIgnoreCase(name);
        } else if (category != null) {
            return productRepository.findByCategoryIgnoreCase(category);
        } else {
            return productRepository.findAll();
        }
    }

}
