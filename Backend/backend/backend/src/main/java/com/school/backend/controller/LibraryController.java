package com.school.backend.controller;

import com.school.backend.entity.Book;
import com.school.backend.entity.BookFine;
import com.school.backend.entity.BookIssue;
import com.school.backend.service.LibraryService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
@CrossOrigin(origins = "*")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @PostMapping("/books")
    public Book addBook(@RequestBody Book book) {
        return libraryService.addBook(book);
    }

    @GetMapping("/books")
    public List<Book> getAllBooks() {
        return libraryService.getAllBooks();
    }

    @GetMapping("/books/{id}")
    public Book getBookById(@PathVariable Long id) {
        return libraryService.getBookById(id);
    }

    @PutMapping("/books/{id}")
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        return libraryService.updateBook(id, book);
    }

    @DeleteMapping("/books/{id}")
    public String deleteBook(@PathVariable Long id) {
        libraryService.deleteBook(id);
        return "Book deleted successfully";
    }

    @PostMapping("/issue")
    public BookIssue issueBook(@RequestBody BookIssue issue) {
        return libraryService.issueBook(issue);
    }

    @PostMapping("/return/{id}")
    public BookIssue returnBook(@PathVariable Long id) {
        return libraryService.returnBook(id);
    }

    @GetMapping("/issues")
    public List<BookIssue> getAllIssues() {
        return libraryService.getAllIssues();
    }

    @GetMapping("/issues/borrower/{borrowerId}")
    public List<BookIssue> getIssuesByBorrower(@PathVariable String borrowerId) {
        return libraryService.getIssuesByBorrower(borrowerId);
    }

    @GetMapping("/fines")
    public List<BookFine> getAllFines() {
        return libraryService.getAllFines();
    }

    @PostMapping("/fines/{id}/pay")
    public BookFine payFine(@PathVariable Long id) {
        return libraryService.payFine(id);
    }
}
