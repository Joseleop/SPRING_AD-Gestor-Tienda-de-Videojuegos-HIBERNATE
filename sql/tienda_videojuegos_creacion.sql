-- =========================================================
--  Práctica Tema 3 - Hibernate
--  Base de datos: tienda_videojuegos
--  Ejecutar como root. Borra y recrea todo desde cero.
-- =========================================================

-- ===== BORRAR TODO LO ANTERIOR =====
DROP DATABASE IF EXISTS tienda_videojuegos;
DROP USER IF EXISTS 'tiendaVideojuegos_user'@'localhost';

-- ===== BASE DE DATOS =====
CREATE DATABASE tienda_videojuegos
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_spanish2_ci;

USE tienda_videojuegos;

-- ===== TABLA =====
CREATE TABLE videojuegos
(
    idVideojuego         INT           NOT NULL AUTO_INCREMENT,
    tituloVideojuego     VARCHAR(100)  NOT NULL,
    plataformaVideojuego VARCHAR(50)   NOT NULL,
    precioVideojuego     DECIMAL(6, 2) NOT NULL,
    PRIMARY KEY (idVideojuego)
);

-- ===== DATOS DE EJEMPLO =====
INSERT INTO videojuegos (tituloVideojuego, plataformaVideojuego, precioVideojuego)
VALUES ('The Legend of Zelda: Tears of the Kingdom', 'Nintendo Switch', 69.99),
       ('Elden Ring', 'PC', 59.99),
       ('EA Sports FC 25', 'PlayStation 5', 79.99);

-- ===== USUARIO DE LA APLICACIÓN =====
CREATE USER 'tiendaVideojuegos_user'@'localhost' IDENTIFIED BY 'master1234';
GRANT SELECT, INSERT, UPDATE, DELETE
ON tienda_videojuegos.* TO 'tiendaVideojuegos_user'@'localhost';
FLUSH PRIVILEGES;