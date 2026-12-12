package com.app.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.exception_handling.ResourseNotFoundException;
import com.app.model.Customer;
import com.app.repository.CustomerRepository;

@Service
@Transactional
public class CustomerServiceImpl implements ICustomerService {

	@Autowired
	private CustomerRepository cusRepo;
	
	// Create a Customer
	@Override
	public Customer createCustomer(Customer request) {
		
		return cusRepo.save(request);
	}


	// Get all customer
	@Override
	public List<Customer> getAllCustomer() {
		
		return cusRepo.findAll();
	}


	// Update Customer details 
	@Override
	public Customer updateCustomer(Long id, Customer request) {
		Customer updCus=cusRepo.findById(id).orElseThrow(()-> new ResourseNotFoundException ("Invalid Customer Id "+id));
		
		updCus.setName(request.getName());
		updCus.setEmail(request.getEmail());
		updCus.setNumber(request.getNumber());
		updCus.setPreferredContactMethod(request.getPreferredContactMethod());
		updCus.setUpdatedAt(LocalDateTime.now());
		return cusRepo.save(updCus);
	}

   // Delete Customer by ID
	@Override
	public void deleteCustomer(Long id) {
		if(cusRepo.existsById(id)) {
			cusRepo.deleteById(id);
		}
		
	}

   // Get a Customer by ID
	@Override
	public Customer getCustomerById(Long id) {
		return cusRepo.findById(id).orElse(null);
	}


	// get a Customer by Email
	@Override
	public Customer getCusByemail(String email) {
		
		return cusRepo.getCustomerByEmail(email).orElse(null);
	}

}
