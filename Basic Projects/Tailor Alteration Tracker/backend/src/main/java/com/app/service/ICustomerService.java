package com.app.service;

import java.util.List;

import com.app.model.Customer;

public interface ICustomerService {

	// create customer 
	Customer createCustomer(Customer request);
	
	//get all customer
	List<Customer> getAllCustomer();
	
	//update customer
	Customer updateCustomer(Long id ,Customer request);
	
	// delete Customer
	void deleteCustomer(Long id);
	
	// get Customer by id
	Customer getCustomerById(Long id);
	
	// get Customer by email
	Customer getCusByemail(String email);
}
