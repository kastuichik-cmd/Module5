package com.module.five.service;

import com.module.five.model.Book;
import com.module.five.model.dto.BookDto;
import org.springframework.stereotype.Service;

@Service
public class BookService {

    public Book createBook(BookDto bookDto) {
        Book book = new Book();
        book.setBookName(bookDto.getBookName());
        book.setId(1L);
        return book;
    }

    public Book updateBook(Long id, BookDto bookDto) {
        Book book = new Book();
        book.setBookName(bookDto.getBookName());
        book.setId(id);
        return book;
    }

    public boolean deleteBook(Long id) {
        return true;
    }
}

