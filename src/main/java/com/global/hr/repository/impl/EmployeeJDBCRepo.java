package com.global.hr.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.global.hr.mapper.EmployeeMapper;
import com.global.hr.model.Employee;
import com.global.hr.repository.EmployeeRepo;

//@Component
@Repository
@Qualifier("employeeJDBCRepo")
public class EmployeeJDBCRepo implements EmployeeRepo {

	@Autowired
	private JdbcTemplate jdbcTemplate;

	@Override
	public int count() {

		return jdbcTemplate.queryForObject("select count(*) from employees", Integer.class);

	}

	@Override
	public Employee findById(Long id) {

		return jdbcTemplate.queryForObject("select id, name, salary from employees where id= ?", new Object[] { id },
				new EmployeeMapper());

//				(rs,rowNum)->
//		 			new Employee(rs.getLong("id"),rs.getString("name"),rs.getDouble("salary"))
//		 			);
	}

	@Override
	public List<Employee> findAll() {
		return jdbcTemplate.query("select id, name, salary from employees", new EmployeeMapper());
	}

	@Override
	public int insert(Employee employee) {
		return jdbcTemplate.update("insert into employees (id,name,salary) values (?,?,?)",
				new Object[] { employee.getId(), employee.getName(), employee.getSalary() });

	}

	@Override
	public int update(Employee employee) {
		return jdbcTemplate.update("update employees set ,name= ? , salary= ?",
				new Object[] { employee.getName(), employee.getSalary() });

	}

	@Override
	public int delete(Long id) {
		return jdbcTemplate.update("delete from employees where id=?", new Object[] { id });

	}

	@Override
	public List<Employee> findByNameandSalary(String name, Double salary) {
		// TODO Auto-generated method stub
		return null;
	}

}
