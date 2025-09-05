package com.spring.demo.controller;

import com.spring.demo.repository.Employee;
import com.spring.demo.service.EmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

/**
 * REST-контроллер для управления сотрудниками через API.
 */
@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	private final EmployeeService employeeService;

	/**
	 * Конструктор контроллера.
	 *
	 * @param employeeService сервис работы с сотрудниками
	 */
	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	/**
	 * Возвращает всех сотрудников.
	 *
	 * @return список сотрудников
	 */
	@GetMapping
	public List<Employee> getAll() {
		return employeeService.findAll();
	}

	/**
	 * Возвращает сотрудника по идентификатору.
	 *
	 * @param id идентификатор сотрудника
	 * @return 200 OK с сотрудником или 404 Not Found
	 */
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getById(@PathVariable Long id) {
		return employeeService.findById(id)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	/**
	 * Создаёт нового сотрудника.
	 *
	 * @param employee данные сотрудника
	 * @return 201 Created с заголовком Location и телом
	 */
	@PostMapping
	public ResponseEntity<Employee> create(@RequestBody Employee employee) {
		Employee saved = employeeService.create(employee);
		return ResponseEntity.created(URI.create("/api/employees/" + saved.getId())).body(saved);
	}

	/**
	 * Обновляет данные сотрудника.
	 *
	 * @param id идентификатор сотрудника
	 * @param employee новые данные
	 * @return 200 OK с обновлённым сотрудником или 404 Not Found
	 */
	@PutMapping("/{id}")
	public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee employee) {
		return employeeService.update(id, employee)
				.map(ResponseEntity::ok)
				.orElse(ResponseEntity.notFound().build());
	}

	/**
	 * Удаляет сотрудника.
	 *
	 * @param id идентификатор сотрудника
	 * @return 204 No Content при успехе или 404 Not Found
	 */
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		boolean removed = employeeService.delete(id);
		return removed ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
	}
}



