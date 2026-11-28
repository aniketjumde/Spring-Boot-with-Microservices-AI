package com.tca.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.tca.entity.Employee;
import com.tca.exception.EmployeeAlreadyExitsException;
import com.tca.service.EmployeeService;

@RestController
public class EmployeeRestController {

	
	@Autowired
	private EmployeeService employeeService;
	
	//Fetch Employee By ID
	@GetMapping("/{id}")
	public ResponseEntity<Employee> findEmployeeById(@PathVariable("id") Integer empno)
	{
		Employee employee=employeeService.findById(empno);
		return ResponseEntity.ok(employee);
	}
	
	//Fetch All Employee
	@GetMapping("/getAllEmployee")
	public ResponseEntity<List<Employee>> fetchAllEmployee()
	{
		List<Employee> empList = employeeService.fetchAllEmployee();

	    return ResponseEntity.status(HttpStatus.OK).body(empList);
	}
	
	
	//Save Employee
	@PostMapping("/create")
	public ResponseEntity<Employee> saveEmployee(@RequestBody Employee employee)
	{
		
		Employee updateEmp=employeeService.saveEmployee(employee);
		
		if(updateEmp==null)
		{
			throw new EmployeeAlreadyExitsException("Employee already exists with empNo: "+ employee.getEmpno());
		}
		
		return ResponseEntity.status(HttpStatus.CREATED).body(updateEmp);
		
	}
	
	
	// Delete Employee
	@DeleteMapping("/{id}")
	 public ResponseEntity<String> removeEmployee( @PathVariable Integer id) {

	        employeeService.removeEmployee(id);

	        return ResponseEntity.status(HttpStatus.OK).body("Employee deleted successfully with ID: " + id);
	    }
	 
	// Update Complete Employee
	 @PutMapping("/{id}")
	 public ResponseEntity<Employee> updateEmployee(@PathVariable Integer id, @RequestBody Employee employee) 
	 {
		 employee.setEmpno(id);

	     Employee updatedEmployee =employeeService.updateEmployee(employee);

	     return ResponseEntity.ok(updatedEmployee);
	 }
	 
	 
 
}
