/*
* File: BookController.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft II-N
* Date: 2026-11-11
* Github: https://github.com/lopnifox
* Licenc: MIT
*/
package com.example.controller;

import java.sql.SQLException;
import java.util.List;

import com.example.model.Book;
import com.example.service.BookService;
import com.example.view.BookView;

public class BookController {

    private final BookService service;
    private final BookView view;

    public BookController(BookService service, BookView view) {
        this.service = service;
        this.view = view;
    }

    public void listBooks() {
        try {
            List<Book> books = service.getBooks();
            view.showBooks(books);
        } catch (SQLException e) {
            view.showError(e.getMessage());
        }
    }
}
