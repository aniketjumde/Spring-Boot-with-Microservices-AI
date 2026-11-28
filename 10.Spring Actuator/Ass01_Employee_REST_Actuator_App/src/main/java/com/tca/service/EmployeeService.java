package com.tca.service;

import java.util.List;

import com.tca.entity.Employee;

public interface EmployeeService {

	public Employee saveEmployee(Employee employee);
	public List<Employee> fetchAllEmployee();
	public Employee findById(Integer empno);
	public boolean removeEmployee(Integer empno);
	public Employee updateEmployee(Employee employee);
	
}
