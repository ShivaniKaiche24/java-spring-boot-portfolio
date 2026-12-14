package com.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.app.expection_handling.ResourceNotFoundException;
import com.app.model.ServiceBooking;
import com.app.repository.ServiceBookingRepository;

@Service
@Transactional
public class ServiceBookingImpl implements IServiceBooking {

	@Autowired
	private ServiceBookingRepository bookRepo;

	 // Create a booking
	@Override
	public ServiceBooking createBookings(ServiceBooking book) {
		
		return bookRepo.save(book);
	}

	// 	Get all bookings
	@Override
	public List<ServiceBooking> getAllBooking() {
		
		return bookRepo.findAll();
	}

	// 	Get booking by ID
	@Override
	public ServiceBooking getBookingById(Long id) {
		return bookRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException ("Invalid Service Booking ID " +id));
	}

	// Get vehicle service history
	@Override
	public List<ServiceBooking> getVehicleById(String vehicleNum) {
		
		return bookRepo.findByVehicleNumber(vehicleNum);
	}

	// Get bookings by status
	@Override
	public List<ServiceBooking> getBookingStatus(String status) {
		
		return bookRepo.findBookingByStatus(status);
	}

	// Updating Booking Details
	@Override
	public ServiceBooking bookingsUpdation(ServiceBooking book, Long id) {
		return bookRepo.save(book) ;
	}

	// Update only Service status
	@Override
	public ServiceBooking statusUpdation(Long id, String status) {
		
		ServiceBooking booking = bookRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException ("Invalid Service Booking ID " +id));
		booking.setStatus(status);
		return bookRepo.save(booking);
	}

	// Delete a booking
	@Override
	public void deleteBooking(Long id) {
		if(bookRepo.existsById(id)) {
			bookRepo.deleteById(id);	
		}

	}


	
	
	
}
