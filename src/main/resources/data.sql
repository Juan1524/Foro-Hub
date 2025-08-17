INSERT INTO USERS (username, password, role) VALUES ('admin', '$2a$10$0GPO9n3QxE4vt3R4xThP9u0t1bWr4rWm1gk0af1fGqP0c6s4zqUYa', 'ADMIN');
-- password for admin is: admin123
INSERT INTO TOPICS (title, message, author, course, status, createdAt, updatedAt) VALUES
('Bienvenida', '¡Este es el primer tópico del Foro Hub!', 'Equipo', 'General', 'OPEN', CURRENT_TIMESTAMP(), CURRENT_TIMESTAMP());
