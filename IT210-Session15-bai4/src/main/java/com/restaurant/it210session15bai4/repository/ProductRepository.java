package com.restaurant.it210session15bai4.repository;

import com.restaurant.it210session15bai4.model.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Query("UPDATE Product p " +
            "SET p.price = p.price - (p.price * :discount / 100) " +
            "WHERE p.category = :category AND p.status = 'ACTIVE'")
    int updatePriceByCategory(@Param("category") String category,
                              @Param("discount") Double discount);
}

//PHẦN A – PHÂN TÍCH & ĐỀ XUẤT
//1. Input / Output
//Input
//categoryName (String)
//discountPercentage (Double)
//Output
//Số lượng sản phẩm đã được cập nhật (int)
//Hoặc Exception nếu dữ liệu không hợp lệ
//2. Hai giải pháp
//Giải pháp 1 – Load entity + update bằng Java
//Repository:
//List<Product> findByCategoryAndStatus(String category, String status);
//Service:
//Lấy 50.000 sản phẩm lên RAM
//Duyệt vòng lặp → tính lại giá
//saveAll() hoặc Dirty Checking
//Giải pháp 2 – UPDATE trực tiếp bằng JPQL
//Repository:
//@Modifying
//@Query("UPDATE Product p SET p.price = p.price - (p.price * :discount / 100) WHERE p.category = :category AND p.status = 'ACTIVE'")
//int updatePriceByCategory(@Param("category") String category,
//                          @Param("discount") Double discount);

//Bang so sanh
//        +----------------------+--------------------------+-----------------------------+
//        | Tiêu chí             | Giải pháp 1 (Load RAM)   | Giải pháp 2 (JPQL UPDATE)   |
//        +----------------------+--------------------------+-----------------------------+
//        | RAM                  | Rất cao (50k object)     | Thấp                        |
//        +----------------------+--------------------------+-----------------------------+
//        | Tốc độ               | Chậm (N query/batch)     | Rất nhanh (1 query)         |
//        +----------------------+--------------------------+-----------------------------+
//        | SQL                  | Nhiều                    | 1 câu UPDATE                |
//        +----------------------+--------------------------+-----------------------------+
//        | Consistency          | An toàn với cache        | Có thể lệch cache           |
//        +----------------------+--------------------------+-----------------------------+
//        | Độ phức tạp          | Dễ code                  | Cần hiểu JPA                |
//        +----------------------+--------------------------+-----------------------------+