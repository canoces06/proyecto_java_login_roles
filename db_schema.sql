-- =====================================================
-- Sistema de Funcionarios - Schema de Base de Datos
-- NOTA IMPORTANTE: Las contraseñas se encriptan automáticamente
-- mediante BCrypt cuando se registran o se crea un usuario desde la aplicación.
-- =====================================================

-- Crear base de datos
CREATE DATABASE IF NOT EXISTS sistema_funcionarios;
USE sistema_funcionarios;

-- Crear tabla tipos_identificacion
CREATE TABLE IF NOT EXISTS tipos_identificacion (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL,
    descripcion VARCHAR(100)
);

-- Crear tabla generos
CREATE TABLE IF NOT EXISTS generos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL
);

-- Crear tabla usuarios para autenticación
CREATE TABLE IF NOT EXISTS usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    email VARCHAR(100) UNIQUE NOT NULL,
    contrasena VARCHAR(255) NOT NULL,
    rol ENUM('admin', 'usuario') DEFAULT 'usuario',
    activo BOOLEAN DEFAULT TRUE,
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Crear tabla funcionarios
CREATE TABLE IF NOT EXISTS funcionarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    documento VARCHAR(20) UNIQUE NOT NULL,
    nombres VARCHAR(50) NOT NULL,
    apellidos VARCHAR(50) NOT NULL,
    correo VARCHAR(100),
    id_usuario INT,
    id_tipo_identificacion INT NOT NULL,
    id_genero INT NOT NULL
);

-- Agregar restricciones de clave foránea (si no existen)
ALTER TABLE funcionarios 
ADD CONSTRAINT fk_tipo_identificacion 
    FOREIGN KEY (id_tipo_identificacion) REFERENCES tipos_identificacion(id),
ADD CONSTRAINT fk_genero 
    FOREIGN KEY (id_genero) REFERENCES generos(id),
ADD CONSTRAINT fk_usuario 
    FOREIGN KEY (id_usuario) REFERENCES usuarios(id);

-- Insertar datos de ejemplo en tipos_identificacion
INSERT INTO tipos_identificacion (nombre, descripcion) VALUES
('Cédula de Ciudadanía', 'Documento de identificación nacional'),
('Pasaporte', 'Documento de viaje internacional'),
('Cédula de Extranjería', 'Documento para extranjeros residentes');

-- Insertar datos de ejemplo en generos
INSERT INTO generos (nombre) VALUES
('Masculino'),
('Femenino'),
('Otro');

-- Insertar datos de ejemplo en usuarios
INSERT INTO usuarios (email, contrasena, rol, activo) VALUES
('juan@example.com', 'password123', 'admin', TRUE),
('maria@example.com', 'password123', 'usuario', TRUE),
('carlos@example.com', 'password123', 'admin', TRUE);

-- Insertar datos de ejemplo en funcionarios
INSERT INTO funcionarios (documento, nombres, apellidos, correo, id_usuario, id_tipo_identificacion, id_genero) VALUES
('1234567890', 'Juan', 'Pérez', 'juan@example.com', 1, 1, 1),
('9876543210', 'María', 'García', 'maria@example.com', 2, 2, 2),
('5555555555', 'Carlos', 'López', 'carlos@example.com', 3, 1, 1);

