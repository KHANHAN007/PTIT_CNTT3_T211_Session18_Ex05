package com.ex05.repository;

import com.ex05.entity.OrderItem;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    @Query("""
            SELECT COUNT(oi) > 0
            FROM OrderItem oi
            WHERE oi.order.user.email = :email
            AND oi.product.id = :productId
            AND oi.order.status = 'COMPLETED'
            """)
    boolean hasUserBoughtProduct(
            @Param("email") String email,
            @Param("productId") Long productId
    );
}