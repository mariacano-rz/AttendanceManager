CREATE DATABASE IF NOT EXISTS asistencia_db;

USE asistencia_db;

CREATE TABLE IF NOT EXISTS asistencia (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    hora_entrada DATETIME,
    hora_salida DATETIME
);