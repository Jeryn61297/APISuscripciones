CREATE DATABASE db_suscripcion;

USE db_suscripcion;

CREATE TABLE suscripcion (
    id_suscripcion INT AUTO_INCREMENT PRIMARY KEY,
    codigo VARCHAR(50) NOT NULL UNIQUE,
    titular VARCHAR(150) NOT NULL,
    precio_mensual DECIMAL(12,2) NOT NULL,
    fecha_alta DATETIME NOT NULL,
    activa BOOLEAN NOT NULL
);

INSERT INTO suscripcion 
(codigo, titular, precio_mensual, fecha_alta, activa) VALUES
('SUS1226001', 'Viviana Sanchez', 99.9, '2026-12-26 00:00:00', TRUE),
('SUS1226002', 'Rachel Jimenez', 99.9, '2026-12-26 02:21:00', TRUE),
('SUS1226003', 'Almadelia Nieto', 49, '2026-12-26 03:48:00', FALSE),
('SUS1226004', 'Daniel Mendoza', 199.9, '2026-12-26 13:20:00', TRUE),
('SUS1226005', 'Vielka Santos', 99.9, '2026-12-27 15:40:00', TRUE),
('SUS1226006', 'Diana Lopez', 49, '2026-12-27 16:03:00', FALSE),
('SUS1226007', 'Tony Andraca', 199.9, '2026-12-27 16:57:00', TRUE),
('SUS1226008', 'Natali Ortiz', 49, '2026-12-27 17:32:00', FALSE),
('SUS1226009', 'Andrea Aguilar', 99.9, '2026-12-27 20:15:00', TRUE),
('SUS1226010', 'Giselle Lopez', 199.9, '2026-12-27 21:47:00', TRUE);

SELECT * 
FROM suscripcion
order by id_suscripcion desc;

SELECT * FROM suscripcion;