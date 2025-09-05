package com.spring.demo.service;

import com.spring.demo.repository.Employee;
import com.spring.demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;

/**
 * Сервисный слой для работы с сотрудниками.
 * Инкапсулирует бизнес-валидацию и взаимодействует с репозиторием.
 */
@Service
public class EmployeeService {

	private final EmployeeRepository employeeRepository;

	/**
	 * Конструктор сервиса.
	 *
	 * @param employeeRepository репозиторий сотрудников
	 */
	public EmployeeService(EmployeeRepository employeeRepository) {
		this.employeeRepository = employeeRepository;
	}

	/**
	 * Возвращает всех сотрудников.
	 *
	 * @return список сотрудников
	 */
	public List<Employee> findAll() {
		return employeeRepository.findAll();
	}

	/**
	 * Ищет сотрудника по идентификатору.
	 *
	 * @param id идентификатор сотрудника
	 * @return найденный сотрудник или пусто
	 */
	public Optional<Employee> findById(Long id) {
		return employeeRepository.findById(id);
	}

	/**
	 * Создаёт нового сотрудника после валидации.
	 *
	 * @param employee данные сотрудника
	 * @return сохранённый сотрудник
	 * @throws IllegalArgumentException если данные некорректны
	 */
	public Employee create(Employee employee) {
		validateEmployee(employee);
		return employeeRepository.save(employee);
	}

	/**
	 * Обновляет существующего сотрудника.
	 *
	 * @param id идентификатор сотрудника
	 * @param updated новые данные
	 * @return обновлённый сотрудник либо пусто, если не найден
	 * @throws IllegalArgumentException если данные некорректны
	 */
	public Optional<Employee> update(Long id, Employee updated) {
		validateEmployee(updated);
		return employeeRepository.findById(id).map(existing -> {
			existing.setFirstName(updated.getFirstName());
			existing.setLastName(updated.getLastName());
			existing.setEmail(updated.getEmail());
			existing.setDateOfBirth(updated.getDateOfBirth());
			existing.setHireDate(updated.getHireDate());
			existing.setPosition(updated.getPosition());
			return employeeRepository.save(existing);
		});
	}

	/**
	 * Удаляет сотрудника по идентификатору.
	 *
	 * @param id идентификатор сотрудника
	 * @return true, если удаление выполнено
	 */
	public boolean delete(Long id) {
		if (employeeRepository.existsById(id)) {
			employeeRepository.deleteById(id);
			return true;
		}
		return false;
	}

	/**
	 * Выполняет бизнес-валидацию данных сотрудника.
	 *
	 * @param employee сотрудник для проверки
	 * @throws IllegalArgumentException если данные некорректны
	 */
	public void validateEmployee(Employee employee) {
		if (employee == null) {
			throw new IllegalArgumentException("Employee is required");
		}
		if (isBlank(employee.getFirstName()) || isBlank(employee.getLastName()) || isBlank(employee.getEmail())
				|| employee.getDateOfBirth() == null || employee.getHireDate() == null || isBlank(employee.getPosition())) {
			throw new IllegalArgumentException("All fields are required");
		}
		// Very simple email validation
		Pattern emailPattern = Pattern.compile("^[^@\n\r]+@[^@\n\r]+\\.[^@\n\r]+$");
		if (!emailPattern.matcher(employee.getEmail()).matches()) {
			throw new IllegalArgumentException("Invalid email");
		}
		// Dates logic: birth before hire, age >= 16
		if (employee.getDateOfBirth().isAfter(employee.getHireDate())) {
			throw new IllegalArgumentException("Date of birth must be before hire date");
		}
		int years = java.time.Period.between(employee.getDateOfBirth(), employee.getHireDate()).getYears();
		if (years < 16) {
			throw new IllegalArgumentException("Employee must be at least 16 at hire date");
		}
	}

	private boolean isBlank(String value) {
		return value == null || value.trim().isEmpty();
	}
}



