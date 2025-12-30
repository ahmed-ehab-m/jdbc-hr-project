package com.global.hr.repository;

import java.util.List;

import com.global.hr.model.Employee;

public interface EmployeeRepo {
	int count();
	Employee findById(Long id);
	List<Employee> findAll();
	public List<Employee> findByNameandSalary(String name, Double salary);
	int insert(Employee employee);
	int update(Employee employee);
	int delete(Long id);
}
