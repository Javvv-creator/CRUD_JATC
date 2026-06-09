DROP DATABASE IF EXISTS crud_db;
CREATE DATABASE crud_db;

USE crud_db;

CREATE TABLE usuarios(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100),
    correo VARCHAR(100)
);

SELECT * FROM usuarios;