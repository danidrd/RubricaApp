CREATE DATABASE IF NOT EXISTS rubrica_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE rubrica_db;

CREATE TABLE IF NOT EXISTS utente (
    id       BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS persona (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome      VARCHAR(100) NOT NULL,
    cognome   VARCHAR(100) NOT NULL,
    indirizzo VARCHAR(255),
    telefono  VARCHAR(50),
    eta       INT,
    utente_id BIGINT,
    FOREIGN KEY (utente_id) REFERENCES utente(id) ON DELETE CASCADE
);

-- Utente di default (da cambiare o eliminare dopo il primo avvio)
INSERT IGNORE INTO utente (username, password) VALUES ('admin', 'admin123');
