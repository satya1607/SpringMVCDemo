package com.example.test.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.test.entity.Employee;
import com.example.test.service.EmployeeService;

@RestController
@RequestMapping("/emp")
public class EmployeeController {
	
 @Autowired
 private EmployeeService empservice;
 
 @PostMapping("/save")
 public Employee saveEmployeeDetails(@RequestBody Employee employee) {
	 
	return empservice.save(employee);
 }
	
 @GetMapping("/displayAll")
 public List<Employee> displayEmployees(){
	return empservice.displayEmployees();
	 
 }

@GetMapping("/display/{empId}")
public Optional<Employee> getEmployeeById(@PathVariable(name="empId")int empId) {
  return empservice.getEmployeeById(empId);
}

}

