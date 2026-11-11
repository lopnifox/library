/*
* File: App.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft II-N
* Date: 2026-11-11
* Github: https://github.com/lopnifox
* Licenc: MIT
*/
package com.example;

import com.example.controller.BookController;
import com.example.database.Database;
import com.example.database.SqliteDatabase;
import com.example.service.BookService;
import com.example.view.BookView;

public class App {

    public static void main(String[] args) {
        Database database = new SqliteDatabase("database/library.db");
        BookService service = new BookService(database);
        BookView view = new BookView();
        BookController controller = new BookController(service, view);

        controller.listBooks();

        database.close();
    }
}
