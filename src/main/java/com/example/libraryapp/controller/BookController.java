package com.example.libraryapp.controller;

import com.example.libraryapp.dto.BookDto;
import com.example.libraryapp.service.BookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    /**
     * Get all books.
     */
    @GetMapping("/all")
    public ResponseEntity<List<BookDto>> findAll() {
        return ResponseEntity.ok(bookService.findAllBooks());
    }

    /**
     * Get book by ID.
     */
    @GetMapping("/{bookId}")
    public  ResponseEntity<BookDto> findById(@PathVariable Long bookId) {
        return ResponseEntity.ok(bookService.findBookById(bookId));
    }

    /**
     * Get books by category.
     */
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<BookDto>> findByCategory(@PathVariable Long categoryId) {
        return ResponseEntity.ok(bookService.findBooksByCategoryId(categoryId));
    }

    /**
     * Post a new book.
     */
    @PostMapping("/add")
    public ResponseEntity<BookDto> addBook(@RequestBody BookDto bookDto) {
        BookDto createdBook = bookService.saveBook(bookDto);
        return ResponseEntity.ok(createdBook);
    }

    /**
     * Post multiple new books.
     */
    @PostMapping("/add-multiple")
    public ResponseEntity<List<BookDto>> addMultipleBooks(@RequestBody List<BookDto> bookDtos) {
        List<BookDto> createdBooks = bookService.saveBooksInTransaction(bookDtos);
        return ResponseEntity.ok(createdBooks);
    }

    /**
     * Update an existing book.
     */
    @PutMapping("/update/{bookId}")
    public ResponseEntity<BookDto> updateBook(@PathVariable Long bookId, @RequestBody BookDto bookDto) {
        BookDto updatedBook = bookService.updateBook(bookId, bookDto);
        return ResponseEntity.ok(updatedBook);
    }

    /**
     * Delete a book by ID.
     */
    @DeleteMapping("/delete/{bookId}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long bookId) {
        bookService.deleteBookById(bookId);
        return ResponseEntity.noContent().build();
    }

}
