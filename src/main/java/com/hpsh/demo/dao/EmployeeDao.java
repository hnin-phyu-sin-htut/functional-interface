package com.hpsh.demo.dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hpsh.demo.dto.EmployeeDto;
import com.hpsh.demo.entity.Employee;

public interface EmployeeDao extends JpaRepository<Employee, Long> {
	
	Optional<Employee> findById(long id);

}
