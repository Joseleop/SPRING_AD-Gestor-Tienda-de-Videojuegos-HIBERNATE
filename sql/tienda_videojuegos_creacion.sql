-- ===== BORRAR TODO LO ANTERIOR =====
DROP DATABASE IF EXISTS tiendavideojuegos;
DROP DATABASE IF EXISTS tienda_videojuegos;
DROP USER IF EXISTS 'tiendaVideojuegos_user'@'localhost';
DROP USER IF EXISTS 'tiendaUser'@'localhost';

-- ===== CREAR DE CERO =====
CREATE DATABASE tienda_videojuegos
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_spanish2_ci;

USE tienda_videojuegos;

CREATE TABLE videojuegos (
    idVideojuego INT          NOT NULL AUTO_INCREMENT,
    titulo       VARCHAR(100) NOT NULL,
    plataforma   VARCHAR(50)  NOT NULL,
    precio       DECIMAL(6,2) NOT NULL,
    PRIMARY KEY (idVideojuego)
);

INSERT INTO videojuegos (titulo, plataforma, precio) VALUES
    ('The Legend of Zelda: Tears of the Kingdom', 'Nintendo Switch', 69.99),
    ('Elden Ring',                                'PC',              59.99),
    ('EA Sports FC 25',                           'PlayStation 5',   79.99);

CREATE USER 'tiendaVideojuegos_user'@'localhost' IDENTIFIED BY 'master1234';
GRANT SELECT, INSERT, UPDATE, DELETE ON tienda_videojuegos.* TO 'tiendaVideojuegos_user'@'localhost';
FLUSH PRIVILEGES;