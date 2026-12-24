package com.example.librarymanagementjpa.repository;

import com.example.librarymanagementjpa.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Tìm đơn hàng theo trạng thái
    List<Order> findByStatus(String status);

    // Tìm đơn hàng theo tên khách hàng
    List<Order> findByCustomerNameContaining(String name);

    @Query("""
    SELECT o
    FROM Order o
    WHERE o.createdAt >= :startDate
      AND o.createdAt < :endDate
      AND o.totalPrice > (
          SELECT AVG(o2.totalPrice)
          FROM Order o2
          WHERE o2.createdAt >= :startDate
            AND o2.createdAt < :endDate
      )
    """)
    List<Order> findHighValueOrders(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );
}