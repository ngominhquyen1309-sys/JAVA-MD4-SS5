
package com.example.librarymanagementjpa.service;

import com.example.librarymanagementjpa.entity.Book;
import com.example.librarymanagementjpa.entity.BorrowTicket;

import com.example.librarymanagementjpa.repository.BookRepository;
import com.example.librarymanagementjpa.repository.BorrowTicketRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import com.example.librarymanagementjpa.dto.BorrowResponseDTO;

@Service
public class BorrowTicketService {

    private final BookRepository bookRepository;
    private final BorrowTicketRepository borrowTicketRepository;

    public BorrowTicketService(
            BookRepository bookRepository,
            BorrowTicketRepository borrowTicketRepository) {

        this.bookRepository = bookRepository;
        this.borrowTicketRepository = borrowTicketRepository;
    }

    @Transactional
    public BorrowResponseDTO borrowBook(Long bookId, String studentName) {

        // 1. Kiểm tra sách có tồn tại không
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Book not found"
                ));

        // 2. Kiểm tra sách đã có người mượn chưa
        boolean isBorrowed =
                borrowTicketRepository.existsByBookIdAndStatus(
                        bookId, "BORROWED"
                );

        if (isBorrowed) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This book is already borrowed"
            );
        }

        // 3. Tạo phiếu mượn mới
        BorrowTicket ticket = new BorrowTicket();

        ticket.setStudentName(studentName);
        ticket.setBorrowDate(LocalDate.now());
        ticket.setStatus("BORROWED");
        ticket.setBook(book);

        /// 4. Lưu phiếu mượn
        BorrowTicket savedTicket = borrowTicketRepository.save(ticket);

// 5. Chuyển Entity sang DTO và trả kết quả
        return new BorrowResponseDTO(
                savedTicket.getStudentName(),
                savedTicket.getBook().getTitle(),
                savedTicket.getBook().getAuthor().getName(),
                savedTicket.getBorrowDate()
        );
    }
}
