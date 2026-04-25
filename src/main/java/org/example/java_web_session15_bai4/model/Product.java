package org.example.java_web_session15_bai4.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private Double price;
    private Integer stockQuantity;
    private String status;
    private LocalDateTime createdAt;

    // Tự động set ngày tạo
    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
