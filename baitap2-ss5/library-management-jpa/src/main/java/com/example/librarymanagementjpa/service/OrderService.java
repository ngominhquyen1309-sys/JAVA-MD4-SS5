package com.example.librarymanagementjpa.service;

import com.example.librarymanagementjpa.model.Order;
import com.example.librarymanagementjpa.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.data.domain.Sort;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    // Lấy danh sách đơn hàng theo trạng thái
    public List<Order> getOrdersByStatus(String status) {
        return orderRepository.findByStatus(status);
    }

    // Lấy danh sách đơn hàng theo tên khách hàng
    public List<Order> getOrdersByCustomerName(String name) {
        return orderRepository.findByCustomerNameContaining(name);
    }

    // Sắp xếp danh sách đơn hàng động
    public List<Order> getAllOrdersSorted(String field, String direction) {

        Sort sort;

        if (direction.equalsIgnoreCase("desc")) {
            sort = Sort.by(Sort.Direction.DESC, field);
        } else {
            sort = Sort.by(Sort.Direction.ASC, field);
        }

        return orderRepository.findAll(sort);
    }
}