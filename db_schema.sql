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

-- Crear tabla funcionarios
CREATE TABLE IF NOT EXISTS funcionarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    documento VARCHAR(20) UNIQUE NOT NULL,
    nombres VARCHAR(50) NOT NULL,
    apellidos VARCHAR(50) NOT NULL,
    correo VARCHAR(100),
    id_tipo_identificacion INT NOT NULL,
    id_genero INT NOT NULL
);

-- Agregar restricciones de clave foránea (si no existen)
ALTER TABLE funcionarios 
ADD CONSTRAINT fk_tipo_identificacion 
    FOREIGN KEY (id_tipo_identificacion) REFERENCES tipos_identificacion(id),
ADD CONSTRAINT fk_genero 
    FOREIGN KEY (id_genero) REFERENCES generos(id);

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

-- Insertar datos de ejemplo en funcionarios
INSERT INTO funcionarios (documento, nombres, apellidos, correo, id_tipo_identificacion, id_genero) VALUES
('1234567890', 'Juan', 'Pérez', 'juan@example.com', 1, 1),
('9876543210', 'María', 'García', 'maria@example.com', 2, 2),
('5555555555', 'Carlos', 'López', 'carlos@example.com', 1, 1);

