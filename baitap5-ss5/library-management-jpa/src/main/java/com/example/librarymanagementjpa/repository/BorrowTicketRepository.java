
package com.example.librarymanagementjpa.repository;

import com.example.librarymanagementjpa.entity.BorrowTicket;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowTicketRepository
        extends JpaRepository<BorrowTicket, Long> {

    boolean existsByBookIdAndStatus(Long bookId, String status);

}
