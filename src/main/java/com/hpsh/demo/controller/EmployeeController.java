package com.hpsh.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hpsh.demo.dto.EmployeeDto;
import com.hpsh.demo.service.EmployeeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/employees")
@RequiredArgsConstructor
public class EmployeeController {

	private final EmployeeService employeeService;
	
	@GetMapping("/find-employee-by-id/{id}")
	public EmployeeDto findEmployeeById(@PathVariable("id") long id) {
		return employeeService.findEmployeeById(id);
	}
	
	@GetMapping("/get-all-employees")
	public void getAllEmployees() {
		employeeService.getAllEmployees();
	}

	@GetMapping("/get-employees-names")
	public List<String> getEmployeeName() {
		return employeeService.getEmployeeName();
	}

	@GetMapping("/high-salary-employees")
	public List<EmployeeDto> highSalaryEmployees() {
		return employeeService.highSalaryEmployees();
	}

}
