package com.spring.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Репозиторий для сущности {@link Employee}.
 * Предоставляет CRUD-операции через Spring Data JPA.
 */
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
}



