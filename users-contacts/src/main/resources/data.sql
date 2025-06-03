-- Roles
INSERT INTO roles (name) VALUES ('Admin'); -- ID 1
INSERT INTO roles (name) VALUES ('Usuario');
INSERT INTO roles (name) VALUES ('Empleado');
INSERT INTO roles (name) VALUES ('Voluntario');
INSERT INTO roles (name) VALUES ('Suscriptor');

-- User
INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Martin', 'Vazquez', 'martin@gmail.com', '12345678', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2004-10-02', CURRENT_TIMESTAMP());

INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Gustavo', 'Mirandez', 'gustavo@outlook.com', '11111111', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2006-10-02', CURRENT_TIMESTAMP());

--
INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Pedro', 'Galdames', 'galdames1@outlook.com', '11111112', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2000-10-02', '2025-03-05 10:00:09');

--
INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Lucia', 'Martinez', 'lucia@outlook.com', '22222222', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1998-06-15', '2025-03-18 14:30:05');

--
INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Carlos', 'Pérez', 'carlos@outlook.com', '33333333', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '1985-12-01', '2025-04-04 09:15:07');

--
INSERT INTO users (first_name, last_name, email, dni, password, birth_date, created_at)
VALUES ('Ana', 'Lopez', 'ana@outlook.com', '44444444', '$2a$12$VbA.U0xNYdMb0YdKCJB/wOvonqWBywftbETieGU/L0hv5LK6Gki4m', '2002-09-20', '2025-04-22 17:45:45');


-- Contact (asociado al User insertado, ID 1)
INSERT INTO contacts (phone, address, user_id)
VALUES ('123456789', 'Calle 16 N51', 1);

INSERT INTO contacts (phone, address, user_id)
VALUES ('111111111', 'Calle loca', 2);

INSERT INTO contacts (phone, address, user_id)
VALUES ('111111112', 'Calle loca', 3);

INSERT INTO contacts (phone, address, user_id)
VALUES ('111111112', 'Calle loca', 4);

INSERT INTO contacts (phone, address, user_id)
VALUES ('111111112', 'Calle loca', 5);

INSERT INTO contacts (phone, address, user_id)
VALUES ('111111112', 'Calle loca', 6);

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
