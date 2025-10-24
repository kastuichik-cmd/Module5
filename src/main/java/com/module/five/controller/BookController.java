package com.module.five.controller;

import com.module.five.advice.BookNotFoundException;
import com.module.five.model.Book;
import com.module.five.model.dto.BookDto;
import com.module.five.service.BookService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/books")
@Slf4j
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping
    public Book getBook() {
        return new Book();
    }

    @GetMapping("/{id}")
    public Book getBookById(@PathVariable Long id) {
        return new Book(id, "Название книги");
    }

    @GetMapping("/search")
    public Book getBookByName(@RequestParam(required = false) String title) {
        return new Book(1L, title);
    }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody BookDto bookDto) {
        Book book = bookService.createBook(bookDto);
        log.info("Получили объект: {} - {}", book.getId(), book.getBookName());

        return ResponseEntity.status(HttpStatus.CREATED).body(book);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id,
                                           @RequestBody BookDto bookDto) {
        if (bookDto == null) throw new BookNotFoundException(id);

        return ResponseEntity.ok(bookService.updateBook(id, bookDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        boolean deleted = bookService.deleteBook(id);
        if (!deleted) throw new BookNotFoundException(id);

        return ResponseEntity.noContent().build();
    }
}
