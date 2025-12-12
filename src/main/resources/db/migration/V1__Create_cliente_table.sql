-- Crear tabla de clientes
CREATE TABLE IF NOT EXISTS clientes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellido VARCHAR(100) NOT NULL,
    fecha_nacimiento DATE NOT NULL,
    edad INT NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_nombre (nombre),
    INDEX idx_apellido (apellido),
    INDEX idx_edad (edad)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Insertar datos de ejemplo
INSERT INTO clientes (nombre, apellido, fecha_nacimiento, edad) VALUES
('Juan', 'Pérez', '1990-05-15', 34),
('María', 'González', '1985-08-22', 39),
('Carlos', 'Rodríguez', '1978-12-10', 45),
('Ana', 'Martínez', '1995-03-28', 29),
('Luis', 'López', '1982-07-19', 42);