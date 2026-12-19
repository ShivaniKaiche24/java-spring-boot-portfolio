package com.app.controller;

import java.util.List;

import org.hibernate.validator.constraints.Range;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.app.dto.EmployeeDTO;
import com.app.model.Employee;
import com.app.service.EmployeeServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employees")
@Validated
public class EmployeeController {

	@Autowired
	private EmployeeServiceImpl empSer;
	
	@PostMapping
	public ResponseEntity<EmployeeDTO> createEmp(@Valid @RequestBody EmployeeDTO emp) {
		return ResponseEntity.status(HttpStatus.CREATED).body(empSer.addEmp(emp));
	}
	
	@GetMapping
	public ResponseEntity<List<EmployeeDTO>> allEmp(){
		return ResponseEntity.ok(empSer.getAllEmp());
	}
	
	@PutMapping("/{empId}")
	public ResponseEntity<EmployeeDTO> updateEmpDetails(@Valid @RequestBody EmployeeDTO emp , @PathVariable Integer empId){
		return ResponseEntity.ok(empSer.updateEmp(emp, empId));
	}
	
	@DeleteMapping("/{empId}")
	public ResponseEntity<String> deleteEmployee(@PathVariable  @Range(min=1,max=2000) Integer empId){
		return ResponseEntity.ok(empSer.deleteEmp(empId));
	}
	
	@GetMapping("/{empId}")
	public ResponseEntity<EmployeeDTO> EmpById(@PathVariable Integer empId){
		return ResponseEntity.ok(empSer.getEmpById(empId));
	}
}
