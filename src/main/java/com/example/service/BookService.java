/*
* File: BookService.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft II-N
* Date: 2026-11-11
* Github: https://github.com/lopnifox
* Licenc: MIT
*/
package com.example.service;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.example.database.Database;
import com.example.model.Book;

public class BookService {

    private final Database database;

    public BookService(Database database) {
        this.database = database;
    }

    public List<Book> getBooks() throws SQLException {
        String sql = "SELECT id, title, author, year, pages FROM books ORDER BY id";
        List<Book> books = new ArrayList<>();
        Connection conn = database.connect();
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(new Book(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("author"),
                        rs.getInt("year"),
                        rs.getInt("pages")));
            }
        }
        return books;
    }
}
