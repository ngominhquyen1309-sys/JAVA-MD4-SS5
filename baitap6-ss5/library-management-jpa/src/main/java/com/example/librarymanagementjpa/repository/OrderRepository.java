package com.example.librarymanagementjpa.repository;

import com.example.librarymanagementjpa.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import com.example.librarymanagementjpa.dto.OrderSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;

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

    @Query("""
    SELECT new com.example.librarymanagementjpa.dto.OrderSummary(
        o.orderCode,
        o.customerName,
        o.totalPrice
    )
    FROM Order o
    """)
    Page<OrderSummary> findAllAndPagination(Pageable pageable);

    @Query("""
    SELECT new com.example.librarymanagementjpa.dto.OrderSummary(
        o.orderCode,
        o.customerName,
        o.totalPrice
    )
    FROM Order o
    WHERE (:status IS NULL OR o.status = :status)
      AND (:minPrice IS NULL OR o.totalPrice >= :minPrice)
    """)
    Page<OrderSummary> filterOrders(
            @Param("status") String status,
            @Param("minPrice") Double minPrice,
            Pageable pageable
    );
}