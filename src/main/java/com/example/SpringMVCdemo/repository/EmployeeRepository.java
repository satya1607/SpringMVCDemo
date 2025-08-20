package com.example.test.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.test.entity.Employee;

@Repository
public interface EmployeeRepository extends MongoRepository<Employee,Integer>{

	List<Employee> findAll();
//	Employee findById(employee.empId);
}
