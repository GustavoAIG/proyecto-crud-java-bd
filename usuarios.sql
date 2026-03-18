CREATE DATABASE IF NOT EXISTS usuarios_db;
USE usuarios_db;

DROP TABLE IF EXISTS usuarios;

CREATE TABLE usuarios (
                          id INT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100),
                          edad INT
);

INSERT INTO usuarios (nombre, edad) VALUES
                                        ('Gustavo', 20),
                                        ('Marco', 21),
                                        ('Zair', 22),
                                        ('Carlos', 21),
                                        ('Axel', 20);