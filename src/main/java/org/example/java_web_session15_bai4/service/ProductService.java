package org.example.java_web_session15_bai4.service;

import lombok.RequiredArgsConstructor;
import org.example.java_web_session15_bai4.repository.ProductRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public int increasePriceByCategory(
            String category,
            String status,
            Double percent
    ) {

        // Bẫy 1: percent không hợp lệ
        if (percent == null || percent <= 0 || percent > 100) {
            throw new IllegalArgumentException("Phần trăm tăng giá không hợp lệ");
        }

        // Bẫy 2: category hoặc status null / rỗng
        if (category == null || category.isBlank()
                || status == null || status.isBlank()) {
            throw new IllegalArgumentException("Category hoặc Status không hợp lệ");
        }

        int updated = productRepository.bulkUpdatePrice(category, status, percent);

        if (updated == 0) {
            throw new RuntimeException("Không có sản phẩm nào được cập nhật");
        }

        return updated;
    }
}
