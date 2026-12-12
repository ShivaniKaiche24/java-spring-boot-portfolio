package com.app.controller;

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

import com.app.model.Customer;
import com.app.service.CustomerServiceImpl;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {

	@Autowired
	private CustomerServiceImpl cusService;
	
	// create customer
	@PostMapping
	public Customer addCustomer(@RequestBody Customer cus) {
		return cusService.createCustomer(cus);
	}
	
	// get all customer details
	@GetMapping
	public List<Customer> getAllCusdetails(){
		return cusService.getAllCustomer();
	}
	
	// update Customer details
	@PutMapping("/{id}")
	public Customer updateCustomerdetails(@PathVariable Long id , @RequestBody Customer cus) {
		return cusService.updateCustomer(id, cus);
	}
	
	//delete Customer
	@DeleteMapping("/{id}")
	public void delCustomer(@PathVariable Long id) {
		cusService.deleteCustomer(id);
	}
	
	//get Customer by Id 
	@GetMapping("/{id}")
	public Customer getCusDetails(@PathVariable Long id) {
		return cusService.getCustomerById(id);
	}
	
	//get Customer by Id 
		@GetMapping("/email/{email}")
		public Customer getCusDetails(@PathVariable("email") String email) {
			return cusService.getCusByemail(email);
		}
}
