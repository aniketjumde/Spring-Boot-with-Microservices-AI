package com.tca.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.tca.entity.Employee;
import com.tca.exception.EmployeeAlreadyExitsException;
import com.tca.exception.EmployeeNotFoundException;
import com.tca.repository.EmployeeRepository;

@Service("employeeService")
public class EmployeeServiceImpl implements EmployeeService {

	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@CachePut(value="emps",key="#employee.empno",unless="#result==null")
	@Override
	public Employee saveEmployee(Employee employee) {
		
		if(employeeRepository.existsById(employee.getEmpno()))
		{
			throw new EmployeeAlreadyExitsException("Employee Aleardy Exits with empNo "+employee.getEmpno());
		}
		else
		{
			return employeeRepository.save(employee);
		}
	}

	
	@Cacheable(value="empList")
	@Override
	public List<Employee> fetchAllEmployee() {
		
		List<Employee> empList=employeeRepository.findAll();
		
		if (empList.isEmpty()) {
	        throw new EmployeeNotFoundException("Employee List is Not Found !!!");
	    }

	    return empList;
	}

	
	@Cacheable(value="emps",key="#empno",unless="#result==null")
	@Override
	public Employee findById(Integer empno) {
				
		if(employeeRepository.existsById(empno))
		{
			return employeeRepository.findById(empno).get();
		}
		else
		{
			throw new EmployeeNotFoundException("Employee is Not Found with an Id "+empno);
		}
		
				
	}

	@CacheEvict(value="emps",key="#empno")
	@Override
	public boolean removeEmployee(Integer empno) {

		
		if(!employeeRepository.existsById(empno))
		{
			throw  new EmployeeNotFoundException("Employee Not Found with empNo: " + empno );
			
		}
       
			employeeRepository.deleteById(empno);
			return true;
	}

	@Override
	public Employee updateEmployee(Employee employee) {
		
		if (!employeeRepository.existsById(employee.getEmpno())) {

			  throw new EmployeeNotFoundException("Employee Not Found with empNo: " + employee.getEmpno()  );

	    }

        return employeeRepository.save(employee);

	}

}
