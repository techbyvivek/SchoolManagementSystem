package com.school.backend.repository;

import com.school.backend.entity.BookFine;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookFineRepository extends JpaRepository<BookFine, Long> {
    List<BookFine> findByBorrowerId(String borrowerId);
    List<BookFine> findByStatus(String status);
}
