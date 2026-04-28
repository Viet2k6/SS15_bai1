package org.example.ss15_bai1;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            int stockQuantity
    );
}


// Method ban đầu:
// List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);

// Lỗi 1: Sai điều kiện giá
// LessThan = < maxPrice
// Trong khi yêu cầu là <= maxPrice
// => Bỏ sót các sản phẩm có giá đúng bằng maxPrice

// Ví dụ:
// maxPrice = 10 triệu
// sản phẩm giá = 10 triệu -> không được trả về

// Lỗi 2: Thiếu điều kiện tồn kho
// Yêu cầu: stockQuantity > 0
// Nhưng method không kiểm tra
// => Vẫn hiển thị sản phẩm đã hết hàng