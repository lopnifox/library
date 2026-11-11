/*
* File: Database.java
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft II-N
* Date: 2026-11-11
* Github: https://github.com/lopnifox
* Licenc: MIT
*/
package com.example.database;

import java.sql.Connection;
import java.sql.SQLException;

public interface Database {

    Connection connect() throws SQLException;

    void close();
}
