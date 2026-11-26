package com.school.backend.repository;

import com.school.backend.entity.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {
    List<BookIssue> findByBorrowerId(String borrowerId);
    List<BookIssue> findByStatus(String status);
}
