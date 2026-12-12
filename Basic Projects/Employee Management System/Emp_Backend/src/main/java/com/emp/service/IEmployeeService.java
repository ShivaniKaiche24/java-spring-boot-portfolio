package com.emp.service;

import java.util.List;
import java.util.Optional;

import com.emp.model.Employee;

public interface IEmployeeService {

	// get all employees
	List<Employee> getAllEmps();
	
	//Add new Employees
	Employee  addEmps(Employee emp);
	
	//delete emp details
	String deleteEmps(int empId);
	
	//Update Employee Details
	Employee updateEmps(Employee emp);
	
	
	// get emp details by specific Id 
	 Employee getEmpDetails(int empId);
	
}
