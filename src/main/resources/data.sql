-- USERS
INSERT INTO users (name, email, password, role, created_at)
VALUES
('Shruti', 'shruti@gmail.com', '1234', 'ROLE_USER', '2026-02-16'),
('Admin', 'admin@gmail.com', '1234', 'ROLE_ADMIN', '2026-02-16'),
('Rahul', 'rahul@gmail.com', '1234', 'ROLE_USER', '2026-02-16')
ON CONFLICT (email) DO NOTHING;


-- TASKS
INSERT INTO task (title, description, priority, status, due_date, user_id)
VALUES
('Study Spring Boot', 'Learn DTO mapping', 'HIGH', 'TODO', '2026-02-20', 1),
('Build Task Manager', 'Backend project', 'MEDIUM', 'IN_PROGRESS', '2026-02-25', 1),
('Prepare Interview', 'Java + Spring', 'HIGH', 'TODO', '2026-03-01', 3),
('Practice Dsa', 'Java + oops', 'MEDIUM', 'TODO', '2026-03-01', 6)
ON CONFLICT DO NOTHING;


-- FIX SEQUENCES (important for PostgreSQL + JPA)
SELECT setval('users_id_seq', (SELECT MAX(id) FROM users));
SELECT setval('task_id_seq', (SELECT MAX(id) FROM task));