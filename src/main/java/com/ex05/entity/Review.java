package com.ex05.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Người đánh giá
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // Sản phẩm được đánh giá
    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    private Integer rating;

    private String comment;

    private LocalDateTime createdDate;
}