
CREATE DATABASE IF NOT EXISTS xuantix_rewards;

USE xuantix_rewards;

CREATE TABLE IF NOT EXISTS usuarios (
    id_usuario INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(150) NOT NULL UNIQUE,
    contrasena VARCHAR(255) NOT NULL,
    puntos INT DEFAULT 0
);
