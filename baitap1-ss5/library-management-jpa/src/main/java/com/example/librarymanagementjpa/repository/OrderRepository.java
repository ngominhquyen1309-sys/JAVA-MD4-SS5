package com.example.librarymanagementjpa.repository;

import com.example.librarymanagementjpa.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {

    // Tìm đơn hàng theo trạng thái
    List<Order> findByStatus(String status);

    // Tìm đơn hàng theo tên khách hàng
    List<Order> findByCustomerNameContaining(String name);
}