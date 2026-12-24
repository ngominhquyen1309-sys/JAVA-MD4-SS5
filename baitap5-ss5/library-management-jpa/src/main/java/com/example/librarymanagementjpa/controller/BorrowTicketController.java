package com.example.librarymanagementjpa.controller;

import com.example.librarymanagementjpa.dto.BorrowResponseDTO;
import com.example.librarymanagementjpa.service.BorrowTicketService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/borrow")
public class BorrowTicketController {

    private final BorrowTicketService borrowTicketService;

    public BorrowTicketController(BorrowTicketService borrowTicketService) {
        this.borrowTicketService = borrowTicketService;
    }

    @PostMapping("/{bookId}")
    public BorrowResponseDTO borrowBook(
            @PathVariable Long bookId,
            @RequestParam String studentName) {

        return borrowTicketService.borrowBook(bookId, studentName);
    }
}