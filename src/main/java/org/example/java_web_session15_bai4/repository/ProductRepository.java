package org.example.java_web_session15_bai4.repository;

import org.example.java_web_session15_bai4.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.price = p.price * (1 + :percent / 100)
        WHERE p.category = :category
          AND p.status = :status
    """)
    int bulkUpdatePrice(
            @Param("category") String category,
            @Param("status") String status,
            @Param("percent") Double percent
    );
}
