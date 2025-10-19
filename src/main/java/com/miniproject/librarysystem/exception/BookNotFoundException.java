package com.miniproject.librarysystem.exception;

class BookNotFoundException extends Exception {
    public BookNotFoundException(String message) {
        super(message);
    }
}