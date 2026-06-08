package com.hpsh.demo;

import java.util.List;

import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;

import com.hpsh.demo.dao.EmployeeDao;
import com.hpsh.demo.entity.Employee;

import lombok.RequiredArgsConstructor;

@SpringBootApplication
@RequiredArgsConstructor
public class FunctionalInterfaceApplication {
	
	/*
	 * Predicate<T>
	 * => boolean test(T t)
	 * 
	 * Function<T, R>
	 * => R apply(T t)
	 * 
	 * Consumer<T>
	 * => void accept(T t)
	 * 
	 * Supplier<T>
	 * => T get()
	 */
	
	private final EmployeeDao employeeDao;
	
	@Bean @Profile("dev")
	public ApplicationRunner runner() {
		return r -> {
			List.of(
						new Employee("John", "IT", 5000),
						new Employee("Mary", "HR", 3000),
						new Employee("Snow", "IT", 6000)
					).forEach(employeeDao::save);		
		};	
	}	

	public static void main(String[] args) {
		SpringApplication.run(FunctionalInterfaceApplication.class, args);
	}

}
