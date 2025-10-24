package com.module.five.advice;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(Long id) {
        super("Книга с id: " + id + " не найдена");
    }
}
