package com.app.service;

import java.util.List;

import com.app.dto.EmployeeDTO;
import com.app.model.Employee;

import jakarta.validation.Valid;

public interface IEmployee {

	// add a employee
	EmployeeDTO addEmp(EmployeeDTO emp);
	
	//get all employee
	List<EmployeeDTO> getAllEmp();
	
	// update employee details;
	EmployeeDTO updateEmp( EmployeeDTO emp, Integer empId);
	
	//delete employee 
	String deleteEmp(Integer empId);
	
	// get employee by Id
	EmployeeDTO getEmpById(Integer id);

	
}
