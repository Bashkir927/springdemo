package com.spring.demo.repository;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;
import jakarta.persistence.Column;

import java.time.LocalDate;
import java.time.Period;

/**
 * Сущность сотрудника.
 */
@Entity
@Table(name = "employees")
public class Employee {

	/**
	 * Уникальный идентификатор сотрудника.
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	/** Имя сотрудника. */
	@Column(name = "first_name", nullable = false)
	private String firstName;
	
	/** Фамилия сотрудника. */
	@Column(name = "last_name", nullable = false)
	private String lastName;
	
	/** Электронная почта (уникальная). */
	@Column(name = "email", unique = true, nullable = false)
	private String email;
	
	/** Дата рождения. */
	@Column(name = "date_of_birth")
	private LocalDate dateOfBirth;
	
	/** Дата найма. */
	@Column(name = "hire_date")
	private LocalDate hireDate;
	
	/** Должность. */
	@Column(name = "position")
	private String position;

	/** Возраст (вычисляемое поле, в БД не хранится). */
	@Transient
	private Integer age;

	/** Конструктор по умолчанию. */
	public Employee() {
	}

	/**
	 * Полный конструктор.
	 *
	 * @param firstName имя
	 * @param lastName фамилия
	 * @param email электронная почта
	 * @param dateOfBirth дата рождения
	 * @param hireDate дата найма
	 * @param position должность
	 */
	public Employee(String firstName, String lastName, String email, LocalDate dateOfBirth, LocalDate hireDate, String position) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.dateOfBirth = dateOfBirth;
		this.hireDate = hireDate;
		this.position = position;
	}

	/** @return идентификатор */
	public Long getId() {
		return id;
	}

	/** @param id идентификатор */
	public void setId(Long id) {
		this.id = id;
	}

	/** @return имя */
	public String getFirstName() {
		return firstName;
	}

	/** @param firstName имя */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/** @return фамилия */
	public String getLastName() {
		return lastName;
	}

	/** @param lastName фамилия */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/** @return email */
	public String getEmail() {
		return email;
	}

	/** @param email электронная почта */
	public void setEmail(String email) {
		this.email = email;
	}

	/** @return дата рождения */
	public LocalDate getDateOfBirth() {
		return dateOfBirth;
	}

	/** @param dateOfBirth дата рождения */
	public void setDateOfBirth(LocalDate dateOfBirth) {
		this.dateOfBirth = dateOfBirth;
	}

	/** @return дата найма */
	public LocalDate getHireDate() {
		return hireDate;
	}

	/** @param hireDate дата найма */
	public void setHireDate(LocalDate hireDate) {
		this.hireDate = hireDate;
	}

	/** @return должность */
	public String getPosition() {
		return position;
	}

	/** @param position должность */
	public void setPosition(String position) {
		this.position = position;
	}

	/**
	 * Возвращает возраст, вычисляемый по дате рождения на текущую дату.
	 *
	 * @return возраст в годах или null, если дата рождения не указана
	 */
	public Integer getAge() {
		if (dateOfBirth == null) {
			return null;
		}
		return Period.between(this.dateOfBirth, LocalDate.now()).getYears();
	}
}



