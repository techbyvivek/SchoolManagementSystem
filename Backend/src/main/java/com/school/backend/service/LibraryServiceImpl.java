package com.school.backend.service;

import com.school.backend.entity.Book;
import com.school.backend.entity.BookFine;
import com.school.backend.entity.BookIssue;
import com.school.backend.repository.BookFineRepository;
import com.school.backend.repository.BookIssueRepository;
import com.school.backend.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class LibraryServiceImpl implements LibraryService {

    private final BookRepository bookRepository;
    private final BookIssueRepository bookIssueRepository;
    private final BookFineRepository bookFineRepository;

    public LibraryServiceImpl(BookRepository bookRepository,
                              BookIssueRepository bookIssueRepository,
                              BookFineRepository bookFineRepository) {
        this.bookRepository = bookRepository;
        this.bookIssueRepository = bookIssueRepository;
        this.bookFineRepository = bookFineRepository;
    }

    @Override
    public Book addBook(Book book) {
        if (book.getCopiesAvailable() == null) {
            book.setCopiesAvailable(book.getCopiesTotal() != null ? book.getCopiesTotal() : 1);
        }
        return bookRepository.save(book);
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found with id: " + id));
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existing = getBookById(id);
        if (book.getTitle() != null) existing.setTitle(book.getTitle());
        if (book.getAuthor() != null) existing.setAuthor(book.getAuthor());
        if (book.getIsbn() != null) existing.setIsbn(book.getIsbn());
        if (book.getCategory() != null) existing.setCategory(book.getCategory());
        if (book.getEdition() != null) existing.setEdition(book.getEdition());
        if (book.getCopiesTotal() != null) existing.setCopiesTotal(book.getCopiesTotal());
        if (book.getCopiesAvailable() != null) existing.setCopiesAvailable(book.getCopiesAvailable());
        if (book.getShelfLocation() != null) existing.setShelfLocation(book.getShelfLocation());
        if (book.getStatus() != null) existing.setStatus(book.getStatus());
        return bookRepository.save(existing);
    }

    @Override
    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }

    @Override
    public BookIssue issueBook(BookIssue issue) {
        if (issue.getBookId() != null) {
            bookRepository.findById(issue.getBookId()).ifPresent(b -> {
                if (b.getCopiesAvailable() != null && b.getCopiesAvailable() > 0) {
                    b.setCopiesAvailable(b.getCopiesAvailable() - 1);
                    if (b.getCopiesAvailable() == 0) b.setStatus("Out of Stock");
                    bookRepository.save(b);
                }
            });
        }
        if (issue.getIssueDate() == null || issue.getIssueDate().isEmpty()) {
            issue.setIssueDate(LocalDate.now().toString());
        }
        return bookIssueRepository.save(issue);
    }

    @Override
    public BookIssue returnBook(Long issueId) {
        BookIssue issue = bookIssueRepository.findById(issueId)
                .orElseThrow(() -> new RuntimeException("Issue record not found with id: " + issueId));
        issue.setStatus("Returned");
        issue.setReturnDate(LocalDate.now().toString());

        if (issue.getBookId() != null) {
            bookRepository.findById(issue.getBookId()).ifPresent(b -> {
                b.setCopiesAvailable((b.getCopiesAvailable() != null ? b.getCopiesAvailable() : 0) + 1);
                b.setStatus("Available");
                bookRepository.save(b);
            });
        }
        return bookIssueRepository.save(issue);
    }

    @Override
    public List<BookIssue> getAllIssues() {
        return bookIssueRepository.findAll();
    }

    @Override
    public List<BookIssue> getIssuesByBorrower(String borrowerId) {
        return bookIssueRepository.findByBorrowerId(borrowerId);
    }

    @Override
    public List<BookFine> getAllFines() {
        return bookFineRepository.findAll();
    }

    @Override
    public BookFine payFine(Long fineId) {
        BookFine fine = bookFineRepository.findById(fineId)
                .orElseThrow(() -> new RuntimeException("Fine not found with id: " + fineId));
        fine.setStatus("Paid");
        fine.setPaidDate(LocalDate.now().toString());
        return bookFineRepository.save(fine);
    }
}
