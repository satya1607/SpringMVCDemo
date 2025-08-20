package com.example.test.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.test.entity.Employee;
import com.example.test.repository.EmployeeRepository;

@Service
public class EmployeeService {
    
	@Autowired
	private EmployeeRepository empRepository;
	public Employee save(Employee employee) {
		return empRepository.save(employee);
			
	}
	
	public List<Employee> displayEmployees(){
		return empRepository.findAll();
	}
	
	public Optional<Employee> getEmployeeById(int empId) {
		Optional<Employee> employee=empRepository.findById(empId);
		return employee;
		
	}
	
}
