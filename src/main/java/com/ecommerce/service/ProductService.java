package com.ecommerce.service;

import com.ecommerce.model.entity.Category;
import com.ecommerce.model.entity.Product;
import com.ecommerce.repository.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public Page<Product> list(String name, Long categoryId, Boolean active, BigDecimal minPrice, BigDecimal maxPrice, Pageable pageable) {
        if (name != null && !name.isBlank()) {
            return productRepository.findByNameContainingIgnoreCase(name, pageable);
        }
        if (categoryId != null) {
            return productRepository.findByCategoryId(categoryId, pageable);
        }
        return productRepository.search(active, minPrice, maxPrice, pageable);
    }

    public Product get(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Product not found"));
    }

    @Transactional
    public Product create(Product product, Category category) {
        product.setCategory(category);
        return productRepository.save(product);
    }

    @Transactional
    public Product updateStock(Long productId, int delta) {
        Product product = get(productId);
        if (delta < 0) {
            product.decreaseStock(Math.abs(delta));
        } else if (delta > 0) {
            product.increaseStock(delta);
        }
        return productRepository.save(product);
    }
}