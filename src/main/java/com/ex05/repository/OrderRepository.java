package com.ex05.repository;

import com.ex05.entity.Order;
import com.ex05.entity.User;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    List<Order> findByUser(User user);

    @Query("""
            SELECT COALESCE(SUM(o.totalMoney), 0)
            FROM Order o
            WHERE o.status = 'COMPLETED'
            AND o.createdDate BETWEEN :startDate AND :endDate
            """)
    BigDecimal calculateRevenue(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}