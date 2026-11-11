/*
* File: library.sql
* Author: Nagy Áron
* Copyright: 2026, Nagy Áron
* Group: Szoft II-N
* Date: 2026-11-11
* Github: https://github.com/lopnifox
* Licenc: MIT
*/

create table books(
  id integer not null primary key autoincrement,
  title varchar(100),
  author varchar(100),
  year integer,
  pages integer
);

INSERT INTO books
(id, title, author, year, pages)
VALUES
(1, 'Egri csillagok', 'Gárdonyi Géza', 1901, 580),
(2, 'A Pál utcai fiúk', 'Molnár Ferenc', 1906, 288),
(3, 'Légy jó mindhalálig', 'Móricz Zsigmond', 1920, 410),
(4, 'Tüskevár', 'Fekete István', 1957, 320),
(5, 'Abigél', 'Szabó Magda', 1970, 450);
