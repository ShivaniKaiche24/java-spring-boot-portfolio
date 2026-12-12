package com.emp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.emp.exception_handling.ResourceNotFoundException;
import com.emp.model.Employee;
import com.emp.repository.EmployeeRepository;

@Service
@Transactional
public class EmployeeServiceImpl implements IEmployeeService {

	//depdency:emp repo
	@Autowired
	private EmployeeRepository empRepo;
	
	
	// get all employees
	public List<Employee> getAllEmps(){
		return empRepo.findAll();
	}

	//Add new Employees
	@Override
	public Employee addEmps(Employee emp) {
		// TODO Auto-generated method stub
		return empRepo.save(emp);
	}

	@Override
	public String deleteEmps(int empId) {
		
		String mesg="Deletion of emps failed";
		if(empRepo.existsById(empId)) {
		empRepo.deleteById(empId);
		mesg="Employee Deleted Successfully , for emp :"+empId;
		}
		return null;
	}

	@Override
	public Employee getEmpDetails(int empId) {
		return empRepo.findById(empId)
				.orElseThrow(()-> new ResourceNotFoundException ("Invalid emp Id " +empId));
	}

	@Override
	public Employee updateEmps( Employee emp) {
		if(empRepo.existsById(emp.getEmpId())) {
			return empRepo.save(emp);
		}
		return null;
	};
}
