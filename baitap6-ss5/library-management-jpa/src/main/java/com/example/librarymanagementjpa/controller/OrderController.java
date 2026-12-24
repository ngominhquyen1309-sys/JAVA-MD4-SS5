package com.example.librarymanagementjpa.controller;

import com.example.librarymanagementjpa.entity.Order;
import com.example.librarymanagementjpa.service.OrderService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.springframework.data.domain.Page;

import com.example.librarymanagementjpa.dto.PaginationResponse;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import com.example.librarymanagementjpa.dto.OrderSummary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.math.BigDecimal;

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

    // Phân trang danh sách đơn hàng
    @GetMapping("/paging")
    public Page<Order> getOrdersPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        return orderService.getOrdersPaged(page, size);
    }

    // Báo cáo đơn hàng có giá trị cao trong tháng hiện tại
    @GetMapping("/high-value")
    public List<Order> getHighValueOrders() {
        return orderService.getHighValueOrders();
    }

    @GetMapping("/findAllAndSearch")
    public PaginationResponse findAllAndSearch(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);

        return orderService.findAllAndPagination(pageable);
    }

    @GetMapping("/filter")
    public Page<OrderSummary> filterOrders(
            @RequestParam(required = false) String status,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id,asc") String sort) {

        String[] sortParams = sort.split(",");

        String sortField = sortParams[0];

        Sort.Direction direction =
                sortParams.length > 1
                        && sortParams[1].equalsIgnoreCase("desc")
                        ? Sort.Direction.DESC
                        : Sort.Direction.ASC;

        Pageable pageable = PageRequest.of(
                page,
                size,
                Sort.by(direction, sortField)
        );

        return orderService.filterOrders(status, minPrice, pageable);
    }
}