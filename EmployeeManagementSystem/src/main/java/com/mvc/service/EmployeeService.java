package com.mvc.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.mvc.model.Employee;
import com.mvc.repository.EmployeeRepository;

@Service
public class EmployeeService {
	private EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		super();
		this.repository = repository;
	}

	public Employee saveEmployee(Employee employee) {
		return repository.save(employee);
	}

	public Employee verify(String email, String password) {
		return repository.findByEmailAndPassword(email, password).orElse(new Employee());
	}

	public List<Employee> getAllEmployees() {
		return repository.findAll();
	}

	public Employee searchUser(int id) {
		return repository.findById(id).orElse(new Employee());
	}

	public Employee searchEmployee(String email) {
		return repository.findByEmail(email).orElse(new Employee());
	}

	public void deleteEmployee(int id) {
		repository.deleteById(id);
	}
	
}
