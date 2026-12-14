package com.app.service;

import java.util.List;

import com.app.model.ServiceBooking;

public interface IServiceBooking {

	// 	Create a booking
	ServiceBooking createBookings(ServiceBooking book);
	
	//  Get all bookings
	List<ServiceBooking> getAllBooking();
	
	// 	Get booking by ID
	ServiceBooking getBookingById(Long id);
	
	// Get vehicle service history
	List<ServiceBooking> getVehicleById(String vehicleNum);
	
	// Get Booking by status
	List<ServiceBooking> getBookingStatus(String status);
		
	// Update Bookings
	ServiceBooking bookingsUpdation (ServiceBooking book , Long id);
	
	// Update only service Status 
	ServiceBooking statusUpdation(Long id ,String status);
	
	// Delete a Booking
	void deleteBooking(Long id);
}
