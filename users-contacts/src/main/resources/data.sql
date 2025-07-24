-- Roles
INSERT INTO roles (name) VALUES ('Admin'); -- ID 1
INSERT INTO roles (name) VALUES ('Usuario');
INSERT INTO roles (name) VALUES ('Empleado');
INSERT INTO roles (name) VALUES ('Voluntario');
INSERT INTO roles (name) VALUES ('Suscriptor');

-- Users
INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Martin', 'Vazquez', 'martin@gmail.com', '35678234', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2004-10-02', CURRENT_TIMESTAMP());

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Gustavo', 'Mirandez', 'gustavo@outlook.com', '28456789', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2006-10-02', CURRENT_TIMESTAMP());

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Pedro', 'Galdames', 'galdames1@outlook.com', '32567891', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2000-10-02', '2025-03-05 10:00:09');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Lucia', 'Martinez', 'lucia@outlook.com', '26789123', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1998-06-15', '2025-03-18 14:30:05');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Carlos', 'Pérez', 'carlos@outlook.com', '18456789', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1985-12-01', '2025-04-04 09:15:07');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Ana', 'Lopez', 'ana@outlook.com', '34123456', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2002-09-20', '2025-04-22 17:45:45');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Sofia', 'Rodriguez', 'sofiarodriguez@gmail.com', '29876543', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1995-03-12', '2025-05-10 11:30:22');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Diego', 'Fernandez', 'diegofernandez@hotmail.com', '31245678', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1992-08-25', '2025-05-15 16:20:15');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Valentina', 'Gutierrez', 'valentinagutierrez@gmail.com', '33456789', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1999-11-08', '2025-05-20 09:45:33');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Mateo', 'Silva', 'mateosilva@gmail.com', '27654321', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2001-01-30', '2025-05-25 13:15:50');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Isabella', 'Morales', 'isabella.morales@outlook.com', '36789012', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1988-07-14', '2025-06-01 10:25:40');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Santiago', 'Herrera', 'santiagoherrera@gmail.com', '25789456', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2003-04-18', '2025-06-05 14:50:28');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Camila', 'Vargas', 'camilavargas@hotmail.com', '38234567', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1996-12-03', '2025-06-10 08:35:12');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Nicolas', 'Castro', 'nicolascastro@gmail.com', '24567890', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1990-09-22', '2025-06-15 12:10:05');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Florencia', 'Mendez', 'florenciamendez@gmail.com', '39567812', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2005-02-28', '2025-06-20 15:40:20');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Joaquin', 'Romero', 'joaquinromero@outlook.com', '22345789', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1987-06-11', '2025-06-25 11:55:45');

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES
    ( 'Lucía', 'Páez', 'lucia.paez@gmail.com', '30876451', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1992-03-15', '2025-06-30 09:23:00'),
    ( 'Tomás', 'Sosa', 'tomas.sosa@yahoo.com', '29455678', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1989-11-04', '2025-07-01 10:15:32'),
    ( 'Valentina', 'Ferreyra', 'valen.ferreyra@hotmail.com', '33224578', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1995-07-21', '2025-07-02 13:45:21'),
    ( 'Matías', 'Peralta', 'matias.peralta@gmail.com', '30123456', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1990-01-10', '2025-07-03 08:12:10'),
    ( 'Camila', 'Gómez', 'camila.gomez@outlook.com', '31228999', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1994-09-09', '2025-07-04 14:30:45');


-- Contacts
INSERT INTO contacts (phone, address, user_id)
VALUES ('351-6789234', 'Calle 16 N°51, Mendiolaza', 1);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-4567890', 'Calle Las Mercedes S/N, Córdoba Capital', 2);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-2345678', 'Calle San Martín 1005, Río Cuarto', 3);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-8901234', 'Calle Colón 800, Villa María', 4);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-5678901', 'Calle 8 N°60, Bell Ville', 5);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-3456789', 'Calle Tornado 55, La Calera', 6);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-7890123', 'Av. Rafael Núñez 4567, Córdoba Capital', 7);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-6543210', 'Calle Belgrano 234, Villa Allende', 8);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-9876543', 'Calle Independencia 890, Jesús María', 9);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-1357924', 'Av. Circunvalación 1523, Córdoba Capital', 10);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-2468135', 'Calle Rivadavia 678, Alta Gracia', 11);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-8642097', 'Calle Mitre 345, Cosquín', 12);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-7531864', 'Av. Olmos 789, Córdoba Capital', 13);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-9517532', 'Calle Sarmiento 456, Villa del Totoral', 14);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-3698741', 'Calle Moreno 123, Unquillo', 15);

INSERT INTO contacts (phone, address, user_id)
VALUES ('351-1472583', 'Av. Fuerza Aérea 2890, Córdoba Capital', 16);

INSERT INTO contacts (phone, address, user_id)
VALUES
    ('351-4421122', 'Av. Colón 1250, Córdoba Capital', 17),
    ('351-3344556', 'San Martín 750, Alta Gracia', 18),
    ('351-5566778', 'Av. Argentina 1010, Villa Allende', 19),
    ('351-6677889', 'Bv. Los Granaderos 890, Córdoba Capital', 20),
    ('351-7788990', 'Ruta E-53 Km 9, Salsipuedes', 21);

-- UserRole (asociar al rol Admin que tiene ID 1)
INSERT INTO user_roles (user_id, role_id)
VALUES (1, 1);

INSERT INTO user_roles (user_id, role_id)
VALUES (1, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (2, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (2, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (3, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (7, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (7, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (8, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (8, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (9, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (9, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (10, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (10, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (11, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (11, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (12, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (12, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (13, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (13, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (14, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (14, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (15, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (15, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES (16, 2);

INSERT INTO user_roles (user_id, role_id)
VALUES (16, 3);

INSERT INTO user_roles (user_id, role_id)
VALUES
    (17, 2),
    (18, 2),
    (19, 2),
    (20, 2),
    (21, 2);
