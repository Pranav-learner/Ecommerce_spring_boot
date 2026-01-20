package com.pranav.ecommerce.service;

import com.pranav.ecommerce.dto.ProductRequest;
import com.pranav.ecommerce.exception.ResourceNotFoundException;
import com.pranav.ecommerce.model.Product;
import com.pranav.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(ProductRequest request) {
        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setStock(request.getStock());

        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(String id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    public void updateStock(String productId, int quantityChange) {
        Product product = getProductById(productId);
        product.setStock(product.getStock() + quantityChange);
        productRepository.save(product);
    }
}