package com.hpsh.demo.service;

import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import com.hpsh.demo.dao.EmployeeDao;
import com.hpsh.demo.dto.EmployeeDto;
import com.hpsh.demo.entity.Employee;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

	private final EmployeeDao employeeDao;
	
	Supplier<Employee> defaultEmployee = () -> new Employee("Unknown", "Unknown", 0);
	
	public EmployeeDto findEmployeeById(long id) {
		return employeeDao
				.findById(id)
				.map(this::toEmployeeDto)
				.orElseGet(() -> toEmployeeDto(defaultEmployee.get()));
	}

	public void getAllEmployees() {
		employeeDao.findAll().stream().map(this::toEmployeeDto).forEach(findAllEmployees);
	}
	
	Consumer<EmployeeDto> findAllEmployees = System.out::println;

	public List<String> getEmployeeName() {
		return employeeDao.findAll().stream().map(getName).toList();
	}

	Function<Employee, String> getName = Employee::getName;

	public List<EmployeeDto> highSalaryEmployees() {
		return employeeDao.findAll().stream().filter(highSalary).map(this::toEmployeeDto).toList();
	}

	Predicate<Employee> highSalary = emp -> emp.getSalary() > 3000;

	public Employee toEmployeeEntity(EmployeeDto employeeDto) {
		Employee employee = new Employee();
		BeanUtils.copyProperties(employeeDto, employee);
		return employee;
	}

	public EmployeeDto toEmployeeDto(Employee employee) {
		EmployeeDto employeeDto = new EmployeeDto();
		BeanUtils.copyProperties(employee, employeeDto);
		return employeeDto;
	}

}
