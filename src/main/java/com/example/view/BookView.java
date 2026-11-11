/*
* File: BookView.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft II-N
* Date: 2026-11-11
* Github: https://github.com/lopnifox
* Licenc: MIT
*/
package com.example.view;

import java.util.List;

import com.example.model.Book;

public class BookView {

    private static final String FORMAT = "%-5s%-22s%-22s%s%n";

    public void showBooks(List<Book> books) {
        System.out.printf(FORMAT, "Id", "Cím", "Szerző", "Év");
        for (Book book : books) {
            System.out.printf(FORMAT,
                    book.getId(),
                    book.getTitle(),
                    book.getAuthor(),
                    book.getYear());
        }
    }

    public void showError(String message) {
        System.err.println("Hiba: " + message);
    }
}
