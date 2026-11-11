/*
* File: SqliteDatabase.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft II-N
* Date: 2026-11-11
* Github: https://github.com/lopnifox
* Licenc: MIT
*/
package com.example.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SqliteDatabase implements Database {

    private final String url;
    private Connection connection;

    public SqliteDatabase(String filePath) {
        this.url = "jdbc:sqlite:" + filePath;
    }

    @Override
    public Connection connect() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(url);
        }
        return connection;
    }

    @Override
    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Hiba a kapcsolat lezárásakor: " + e.getMessage());
        }
    }
}
