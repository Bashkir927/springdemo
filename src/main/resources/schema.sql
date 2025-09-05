-- Создание таблицы employees для PostgreSQL
CREATE TABLE IF NOT EXISTS employees (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) UNIQUE NOT NULL,
    date_of_birth DATE,
    hire_date DATE,
    position VARCHAR(255)
);

-- Создание индекса для поиска по email
CREATE INDEX IF NOT EXISTS idx_employees_email ON employees(email);

-- Создание индекса для поиска по фамилии
CREATE INDEX IF NOT EXISTS idx_employees_last_name ON employees(last_name);

