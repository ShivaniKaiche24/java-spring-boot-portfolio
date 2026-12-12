package com.emp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.emp.model.Employee;
import com.emp.service.EmployeeServiceImpl;

@RestController
@RequestMapping("/api/emps")
public class EmployeeController {

	@Autowired
	private EmployeeServiceImpl empSerImp;
	
	@GetMapping
	public List<Employee> listALlEmps(){
		System.out.print("in list emps");
		return empSerImp.getAllEmps();
	}
	// Add req Handling Method to create new Employees
	@PostMapping
	public Employee createNewEMp(@RequestBody Employee emp) {
		return empSerImp.addEmps(emp);
	}
	//Delete Emp by Id
	@DeleteMapping("/{empId}")
	public String delEmp(@PathVariable int empId) {
		System.out.println("Employee Details Updated ");
	   return empSerImp.deleteEmps(empId);
	}
	// Get Emp Details by Id
	@GetMapping("/{empId}")
	public Employee getEmpById(@PathVariable int empId) {
		return empSerImp.getEmpDetails(empId);
	}
	
	//Update Employee Details
	@PutMapping
	public Employee updateEmp(@RequestBody Employee emp) {
		System.out.println(" in update emp " + emp);
		return empSerImp.updateEmps(emp);
		
		
	}
	
}
