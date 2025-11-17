-- 1️⃣ Crear base de datos y usarla
CREATE DATABASE IF NOT EXISTS techdam;
USE techdam;

-- 2️⃣ Crear tablas
CREATE TABLE IF NOT EXISTS empleados (
                                         id INT AUTO_INCREMENT PRIMARY KEY,
                                         nombre VARCHAR(100),
    departamento VARCHAR(50),
    salario DECIMAL(10,2),
    activo BOOLEAN DEFAULT TRUE
    );

CREATE TABLE IF NOT EXISTS proyectos (
                                         id INT AUTO_INCREMENT PRIMARY KEY,
                                         nombre VARCHAR(100),
    presupuesto DECIMAL(10,2)
    );

CREATE TABLE IF NOT EXISTS asignaciones (
                                            id INT AUTO_INCREMENT PRIMARY KEY,
                                            id_empleado INT,
                                            id_proyecto INT,
                                            fecha_asignacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                                            FOREIGN KEY (id_empleado) REFERENCES empleados(id),
    FOREIGN KEY (id_proyecto) REFERENCES proyectos(id)
    );

-- 3️⃣ Insertar datos de prueba
INSERT INTO empleados (nombre, departamento, salario) VALUES
                                                          ('Ana', 'TI', 2000.00),
                                                          ('Luis', 'TI', 1800.00),
                                                          ('Marta', 'HR', 2200.00),
                                                          ('Pedro', 'Finanzas', 2100.00),
                                                          ('Carlos', 'HR', 2300.00);

INSERT INTO proyectos (nombre, presupuesto) VALUES
                                                ('Proyecto Alpha', 5000.00),
                                                ('Proyecto Beta', 8000.00),
                                                ('Proyecto Gamma', 7000.00),
                                                ('Proyecto Delta', 6000.00),
                                                ('Proyecto Epsilon', 9000.00);

-- 4️⃣ Procedimientos almacenados
DELIMITER $$
CREATE PROCEDURE actualizar_salario_departamento(
    IN p_departamento VARCHAR(50),
    IN p_porcentaje DECIMAL(5,2),
    OUT p_empleados_actualizados INT
)
BEGIN
UPDATE empleados
SET salario = salario * (1 + p_porcentaje / 100)
WHERE departamento = p_departamento AND activo = TRUE;
SET p_empleados_actualizados = ROW_COUNT();
END$$

DELIMITER $$

CREATE PROCEDURE asignar_empleado_a_proyecto(
    IN p_id_empleado INT,
    IN p_id_proyecto INT
)
BEGIN
INSERT INTO asignaciones (id_empleado, id_proyecto)
VALUES (p_id_empleado, p_id_proyecto);
END$$

DELIMITER ;


-- 5️⃣ Función almacenada
DELIMITER $$
CREATE FUNCTION total_presupuesto() RETURNS DECIMAL(10,2)
    DETERMINISTIC
BEGIN
    DECLARE total DECIMAL(10,2);
SELECT SUM(presupuesto) INTO total FROM proyectos;
RETURN total;
END$$
DELIMITER ;