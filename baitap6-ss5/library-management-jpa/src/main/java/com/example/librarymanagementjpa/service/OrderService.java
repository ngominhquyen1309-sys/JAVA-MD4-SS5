package com.example.librarymanagementjpa.service;

import com.example.librarymanagementjpa.entity.Order;
import com.example.librarymanagementjpa.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.example.librarymanagementjpa.dto.OrderSummary;
import com.example.librarymanagementjpa.dto.PaginationResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.math.BigDecimal;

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

    // Phân trang danh sách đơn hàng
    public Page<Order> getOrdersPaged(int page, int size) {

        PageRequest pageable = PageRequest.of(
                page,
                size,
                Sort.by("createdAt").descending()
        );

        return orderRepository.findAll(pageable);
    }

    // Lấy danh sách đơn hàng có giá trị cao trong tháng hiện tại
    public List<Order> getHighValueOrders() {

        LocalDate today = LocalDate.now();

        LocalDateTime startDate = today
                .withDayOfMonth(1)
                .atStartOfDay();

        LocalDateTime endDate = today
                .withDayOfMonth(1)
                .plusMonths(1)
                .atStartOfDay();

        return orderRepository.findHighValueOrders(startDate, endDate);
    }

    public PaginationResponse findAllAndPagination(Pageable pageable) {

        Page<OrderSummary> orderPage =
                orderRepository.findAllAndPagination(pageable);

        PaginationResponse response = new PaginationResponse();

        response.setData(orderPage.getContent());
        response.setTotalPage(orderPage.getTotalPages());
        response.setTotalElement(orderPage.getTotalElements());
        response.setCurrentPage(orderPage.getNumber());

        return response;
    }

    public Page<OrderSummary> filterOrders(
            String status,
            BigDecimal minPrice,
            Pageable pageable) {

        Double price = (minPrice != null)
                ? minPrice.doubleValue()
                : null;

        return orderRepository.filterOrders(
                status,
                price,
                pageable
        );
    }
}