package com.pierre.microservices.product.controller;

import com.pierre.microservices.product.dto.ProductRequest;
import com.pierre.microservices.product.dto.ProductResponse;
import com.pierre.microservices.product.model.Product;
import com.pierre.microservices.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@RequestBody ProductRequest productRequest) {
     return productService.createProduct(productRequest);
    }

    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }
}
