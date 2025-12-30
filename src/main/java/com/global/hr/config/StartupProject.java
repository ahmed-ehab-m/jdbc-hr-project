package com.global.hr.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import com.global.hr.model.Employee;
import com.global.hr.repository.EmployeeRepo;

@Component
public class StartupProject implements CommandLineRunner {
	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Autowired
	@Qualifier("employeeNamedParameterJDBCRepo")
	private EmployeeRepo employeeRepo;

	@Override
	public void run(String... args) throws Exception {
		jdbcTemplate.execute("DROP TABLE IF EXISTS employees");	
		jdbcTemplate.execute("CREATE TABLE employees(id SERIAL, name VARCHAR(255), salary NUMERIC(15,2))");
		if (employeeRepo.count() == 0) {
			employeeRepo.insert(new Employee(1L, "ahmed", 20000.0));
			employeeRepo.insert(new Employee(2L, "mohamed", 35000.0));
			employeeRepo.insert(new Employee(3L, "youssef", 50000.0));	 
		} 

	}

}
