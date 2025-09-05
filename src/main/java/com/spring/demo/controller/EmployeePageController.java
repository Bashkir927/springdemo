package com.spring.demo.controller;

import com.spring.demo.service.EmployeeService;
import com.spring.demo.repository.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.Objects;

/**
 * MVC-контроллер для отображения и добавления сотрудников через веб-страницы.
 */
@Controller
public class EmployeePageController {

	private final EmployeeService employeeService;

	/**
	 * Конструктор контроллера страниц.
	 *
	 * @param employeeService сервис сотрудников
	 */
	public EmployeePageController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	/**
	 * Страница списка сотрудников, с режимом добавления.
	 * При первом запуске, если БД пуста, автоматически включает режим добавления.
	 *
	 * @param add признак ручного открытия режима добавления
	 * @param error признак ошибки при предыдущей отправке формы
	 * @param model модель представления
	 * @return имя шаблона Thymeleaf
	 */
	@GetMapping("/employees")
	public String employees(@RequestParam(value = "add", required = false) String add,
							@RequestParam(value = "error", required = false) String error,
							Model model) {
		boolean addMode = Objects.nonNull(add);
		boolean hasError = Objects.nonNull(error);
		model.addAttribute("employees", employeeService.findAll());
		// Автовключение addMode при первом запуске (пустая БД)
		if (!addMode && !hasError && model.getAttribute("employees") instanceof java.util.List list && list.isEmpty()) {
			addMode = true;
		}
		model.addAttribute("addMode", addMode || hasError);
		model.addAttribute("hasError", hasError);
		return "employees";
	}

	/**
	 * Обрабатывает отправку формы добавления сотрудника.
	 *
	 * @return редирект на список сотрудников или возврат на страницу с ошибкой
	 */
	@PostMapping("/employees/add")
	public String addEmployee(@RequestParam("firstName") String firstName,
							@RequestParam("lastName") String lastName,
							@RequestParam("email") String email,
							@RequestParam("dateOfBirth") String dateOfBirth,
							@RequestParam("hireDate") String hireDate,
							@RequestParam("position") String position,
							Model model) {
		try {
			LocalDate dob = LocalDate.parse(dateOfBirth);
			LocalDate hd = LocalDate.parse(hireDate);
			Employee employee = new Employee(firstName, lastName, email, dob, hd, position);
			employeeService.create(employee);
			return "redirect:/employees";
		} catch (Exception ex) {
			model.addAttribute("employees", employeeService.findAll());
			model.addAttribute("addMode", true);
			model.addAttribute("hasError", true);
			return "employees";
		}
	}

}




