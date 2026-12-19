package com.app.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.dto.EmployeeDTO;
import com.app.exception_handling.ResourceNotFoundException;
import com.app.model.Employee;
import com.app.repository.EmployeeRepository;

import jakarta.validation.Valid;



@Service
@Transactional
public class EmployeeServiceImpl implements IEmployee {

	@Autowired
	private EmployeeRepository empRepo;
	
	//dep:model mapper for mapping dto-->entity
	@Autowired
	private ModelMapper mapper;
	
	@Override
	public EmployeeDTO addEmp(EmployeeDTO empDto) {
		// map DTO-->entity
	Employee employee=mapper.map(empDto,Employee.class);
	 // persist emp details in db
		Employee persistentEmp=empRepo.save(employee);
		//map entity-->DTO
		return mapper.map(persistentEmp, EmployeeDTO.class);
	}

	@Override
	public List<EmployeeDTO> getAllEmp() {
		return empRepo.findAll().stream().map(emp->mapper.map(emp, EmployeeDTO.class)).toList();
	}

	@Override
	public EmployeeDTO updateEmp(@Valid EmployeeDTO empDto, Integer empId) {
		
		// map DTO---> entity 
		Employee emp=mapper.map(empDto, Employee.class);
		
		
		Employee updEmp= empRepo.findById(empId).orElseThrow(()-> new ResourceNotFoundException("Invalid Employee Id "+ empId));
		updEmp.setName(emp.getName());
		updEmp.setLastName(emp.getLastName());
		updEmp.setDepartment(emp.getDepartment());
		updEmp.setEmail(emp.getEmail());
		updEmp.setPassword(emp.getPassword());
		updEmp.setSalary(emp.getSalary());
		updEmp.setWorkLocation(emp.getWorkLocation());
		updEmp.setJoinDate(emp.getJoinDate());
		Employee persistentEmp= empRepo.save(updEmp) ;
		// map entity--->dto
		return mapper.map(persistentEmp, EmployeeDTO.class);
	}

	@Override
	public String deleteEmp(Integer empId) {
		String msg=" ";
		if(empRepo.existsById(empId)) {
			empRepo.deleteById(empId);
			return msg="Employee Deleted Successfully !!!! ";
		}
		
		return  msg ="Employee Deletetion Unsuccessful !!!! " + "Invalid Employee ID " + empId;
	}

	@Override
	public EmployeeDTO getEmpById(Integer empId) {
		Employee emp= empRepo.findById(empId)
				.orElseThrow(()-> new ResourceNotFoundException("Invalid Employee Id: "+empId));
		
		return mapper.map(emp, EmployeeDTO.class);
		
	}

	

	
} 
