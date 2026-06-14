package com.example.inventory.controller;


import com.example.inventory.entity.Product;
import com.example.inventory.service.ProductService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {

    private final ProductService productService;

    public InventoryController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/{productId}")
    public Product getProduct(@PathVariable Long productId) {
        return productService.getById(productId);
    }

    @PutMapping("/{productId}/reduce")
    public Product reduceStock(@PathVariable Long productId,
                               @RequestParam int quantity) {
        return productService.reduceQuantity(productId, quantity);
    }

}
