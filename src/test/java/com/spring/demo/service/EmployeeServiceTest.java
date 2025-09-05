package com.spring.demo.service;

import com.spring.demo.repository.Employee;
import com.spring.demo.repository.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    @Test
    void testFindNextAvailableId_WithGaps() {
        // Создаем сотрудников с ID 1, 3, 5 (пропуски на 2 и 4)
        Employee emp1 = new Employee("John", "Doe", "john@test.com", LocalDate.of(1990, 1, 1), LocalDate.of(2020, 1, 1), "DEV");
        emp1.setId(1L);
        
        Employee emp3 = new Employee("Jane", "Smith", "jane@test.com", LocalDate.of(1992, 1, 1), LocalDate.of(2021, 1, 1), "QA");
        emp3.setId(3L);
        
        Employee emp5 = new Employee("Bob", "Johnson", "bob@test.com", LocalDate.of(1988, 1, 1), LocalDate.of(2019, 1, 1), "PM");
        emp5.setId(5L);

        List<Employee> employees = Arrays.asList(emp1, emp3, emp5);
        when(employeeRepository.findAll()).thenReturn(employees);

        // Создаем нового сотрудника
        Employee newEmployee = new Employee("Alice", "Brown", "alice@test.com", LocalDate.of(1995, 1, 1), LocalDate.of(2022, 1, 1), "DEV");
        when(employeeRepository.save(any(Employee.class))).thenReturn(newEmployee);

        Employee saved = employeeService.create(newEmployee);

        // Проверяем, что ID был установлен в 2 (первая свободная позиция)
        assertEquals(2L, newEmployee.getId());
        verify(employeeRepository).save(newEmployee);
    }

    @Test
    void testFindNextAvailableId_Sequential() {
        // Создаем сотрудников с ID 1, 2, 3
        Employee emp1 = new Employee("John", "Doe", "john@test.com", LocalDate.of(1990, 1, 1), LocalDate.of(2020, 1, 1), "DEV");
        emp1.setId(1L);
        
        Employee emp2 = new Employee("Jane", "Smith", "jane@test.com", LocalDate.of(1992, 1, 1), LocalDate.of(2021, 1, 1), "QA");
        emp2.setId(2L);
        
        Employee emp3 = new Employee("Bob", "Johnson", "bob@test.com", LocalDate.of(1988, 1, 1), LocalDate.of(2019, 1, 1), "PM");
        emp3.setId(3L);

        List<Employee> employees = Arrays.asList(emp1, emp2, emp3);
        when(employeeRepository.findAll()).thenReturn(employees);

        // Создаем нового сотрудника
        Employee newEmployee = new Employee("Alice", "Brown", "alice@test.com", LocalDate.of(1995, 1, 1), LocalDate.of(2022, 1, 1), "DEV");
        when(employeeRepository.save(any(Employee.class))).thenReturn(newEmployee);

        Employee saved = employeeService.create(newEmployee);

        // Проверяем, что ID был установлен в 4 (следующая позиция после 3)
        assertEquals(4L, newEmployee.getId());
        verify(employeeRepository).save(newEmployee);
    }

    @Test
    void testFindNextAvailableId_EmptyDatabase() {
        // Пустая база данных
        when(employeeRepository.findAll()).thenReturn(List.of());

        // Создаем нового сотрудника
        Employee newEmployee = new Employee("Alice", "Brown", "alice@test.com", LocalDate.of(1995, 1, 1), LocalDate.of(2022, 1, 1), "DEV");
        when(employeeRepository.save(any(Employee.class))).thenReturn(newEmployee);

        Employee saved = employeeService.create(newEmployee);

        // Проверяем, что ID был установлен в 2 (первая позиция после зарезервированного 1)
        assertEquals(2L, newEmployee.getId());
        verify(employeeRepository).save(newEmployee);
    }
}






