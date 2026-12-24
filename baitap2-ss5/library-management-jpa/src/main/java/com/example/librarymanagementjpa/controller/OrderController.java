package com.example.librarymanagementjpa.controller;

import com.example.librarymanagementjpa.model.Order;
import com.example.librarymanagementjpa.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // Tìm đơn hàng theo trạng thái
    @GetMapping("/searchStatus")
    public List<Order> searchByStatus(@RequestParam String status) {
        return orderService.getOrdersByStatus(status);
    }

    // Tìm đơn hàng theo tên khách hàng
    @GetMapping("/searchByCustomer")
    public List<Order> searchByCustomer(
            @RequestParam String customerName) {
        return orderService.getOrdersByCustomerName(customerName);
    }

    // Sắp xếp danh sách đơn hàng
    @GetMapping("/sort")
    public List<Order> getAllOrdersSorted(
            @RequestParam String sortBy,
            @RequestParam(defaultValue = "asc") String dir) {

        return orderService.getAllOrdersSorted(sortBy, dir);
    }
}