package com.restaurant.it210session15bai4.service;

import com.restaurant.it210session15bai4.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Transactional
    public int applyDiscount(String categoryName, Double discountPercentage) {

        if (discountPercentage == null || discountPercentage < 0 || discountPercentage > 100) {
            throw new IllegalArgumentException("Discount phải nằm trong khoảng 0 - 100");
        }

        int updatedRows = productRepository.updatePriceByCategory(categoryName, discountPercentage);

        if (updatedRows == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm nào để cập nhật");
        }

        return updatedRows;
    }
}