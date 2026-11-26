package com.school.backend.service;

import com.school.backend.entity.Book;
import com.school.backend.entity.BookFine;
import com.school.backend.entity.BookIssue;
import java.util.List;

public interface LibraryService {
    Book addBook(Book book);
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book updateBook(Long id, Book book);
    void deleteBook(Long id);

    BookIssue issueBook(BookIssue issue);
    BookIssue returnBook(Long issueId);
    List<BookIssue> getAllIssues();
    List<BookIssue> getIssuesByBorrower(String borrowerId);

    List<BookFine> getAllFines();
    BookFine payFine(Long fineId);
}
