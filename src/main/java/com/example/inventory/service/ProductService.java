package com.example.inventory.service;

import com.example.inventory.entity.Product;
import com.example.inventory.exception.InsufficientStockException;
import com.example.inventory.exception.ProductNotFoundException;
import com.example.inventory.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product getById(Long productId) {
        return productRepository.findById(productId)
                .orElseThrow(() -> new ProductNotFoundException(
                        "Product not found: " + productId));
    }

    public Product reduceQuantity(Long productId, int quantity) {
        Product product = getById(productId);
        if (product.getQuantity() < quantity) {
            throw new InsufficientStockException(
                    "Insufficient stock for product " + productId
                            + ". Available: " + product.getQuantity()
                            + ", requested: " + quantity);
        }
        product.setQuantity(product.getQuantity() - quantity);
        return productRepository.save(product);
    }
}
