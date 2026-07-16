CREATE DATABASE IF NOT EXISTS lenceria_db
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE lenceria_db;

-- Tabla de ventas
CREATE TABLE IF NOT EXISTS ventas (
    id_venta        INT AUTO_INCREMENT PRIMARY KEY,
    fecha_venta     DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    cliente         VARCHAR(100) NOT NULL,
    producto        VARCHAR(150) NOT NULL,
    categoria       ENUM('Brasier','Panty','Conjunto','Baby Doll','Pijama','Otro') NOT NULL,
    talla           VARCHAR(10) NOT NULL,
    color           VARCHAR(40),
    cantidad        INT NOT NULL CHECK (cantidad > 0),
    precio_unitario DECIMAL(10,2) NOT NULL CHECK (precio_unitario >= 0),
    total           DECIMAL(10,2) AS (cantidad * precio_unitario) STORED,
    metodo_pago     ENUM('Efectivo','Tarjeta','Transferencia','Nequi','Daviplata') NOT NULL,
    vendedor        VARCHAR(80)
) ENGINE=InnoDB;

-- Datos de ejemplo
INSERT INTO ventas (cliente, producto, categoria, talla, color, cantidad, precio_unitario, metodo_pago, vendedor) VALUES
('María López',   'Brasier encaje floral', 'Brasier',   '34B', 'Negro', 2, 45000.00, 'Tarjeta',       'Ana'),
('Laura Gómez',   'Conjunto satín',        'Conjunto',  'M',   'Rojo',  1, 89000.00, 'Efectivo',      'Ana'),
('Sofía Ramírez', 'Baby Doll transparente','Baby Doll', 'S',   'Blanco',1, 120000.00,'Transferencia', 'Carla'),
('Diana Torres',  'Pack 3 panties',        'Panty',     'L',   'Varios',3, 25000.00, 'Nequi',         'Carla');

-- Usuario para la aplicacion (ajusta la contraseña)
CREATE USER IF NOT EXISTS 'lenceria_user'@'localhost' IDENTIFIED BY 'lenceria123';
GRANT ALL PRIVILEGES ON lenceria_db.* TO 'lenceria_user'@'localhost';
FLUSH PRIVILEGES;
