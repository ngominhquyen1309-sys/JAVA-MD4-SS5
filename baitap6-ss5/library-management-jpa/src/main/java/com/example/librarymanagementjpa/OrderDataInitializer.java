package com.example.librarymanagementjpa;

import com.example.librarymanagementjpa.entity.Order;
import com.example.librarymanagementjpa.repository.OrderRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class OrderDataInitializer implements CommandLineRunner {

    private final OrderRepository orderRepository;

    public OrderDataInitializer(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public void run(String... args) {

        if (orderRepository.count() > 0) {
            System.out.println("Orders already exist!");
            return;
        }

        String[] names = {
                "Nguyen Van A", "Tran Thi B", "Le Van C",
                "Pham Thi D", "Hoang Van E"
        };

        String[] statuses = {
                "PENDING", "SHIPPING", "DELIVERED", "CANCELLED"
        };

        for (int i = 1; i <= 20; i++) {

            Order order = new Order();

            order.setOrderCode(String.format("ORD%03d", i));
            order.setCustomerName(names[(i - 1) % names.length]);
            order.setTotalPrice(100000.0 * i);
            order.setStatus(statuses[(i - 1) % statuses.length]);
            order.setCreatedAt(LocalDateTime.now().minusDays(i));

            orderRepository.save(order);
        }

        System.out.println("20 sample orders created successfully!");
    }
}