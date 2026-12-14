package com.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.app.model.ServiceBooking;
import com.app.service.ServiceBookingImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/bookings")
public class ServiceBookingController {
	
	@Autowired
	private ServiceBookingImpl bookService;
	
	//Add bookings 
		@PostMapping
		public ResponseEntity<ServiceBooking> addBooking(@Valid @RequestBody ServiceBooking book) {
			return ResponseEntity.status(HttpStatus.CREATED).body(bookService.createBookings(book));
		}
	
	// 	Get all bookings
	@GetMapping
	public ResponseEntity<List<ServiceBooking>> allBookings(){
		return ResponseEntity.ok(bookService.getAllBooking());
	}

	// Get Booking By Id
	@GetMapping("/{id}")
	public ResponseEntity<ServiceBooking> bookingById( @PathVariable Long id) {
		return ResponseEntity.ok(bookService.getBookingById(id));
	}
	
	// Get vehicle service history
	@GetMapping("/vehicle/{vehNum}")
	public ResponseEntity<List<ServiceBooking>> getVehicleHistory(@PathVariable String vehNum) {
		return ResponseEntity.ok(bookService.getVehicleById(vehNum)) ;
	}
	
	// Get bookings by status
	@GetMapping("/status/{status}")
	public ResponseEntity<List<ServiceBooking>>getBookByStatus(@PathVariable String status){
		return ResponseEntity.ok(bookService.getBookingStatus(status));
	}
	
	// Update Booking details
	@PutMapping("/{id}")
	public ResponseEntity<ServiceBooking> updateBooking(@RequestBody ServiceBooking booking , Long id) {
		return ResponseEntity.ok(bookService.bookingsUpdation(booking, id));
	}
	
	// 	Update only service status
	@PatchMapping("/{id}/status")
	public ResponseEntity<ServiceBooking> updateServiceStatus(@PathVariable Long id, @RequestParam String status) {
		return ResponseEntity.ok(bookService.statusUpdation(id,status));
	}
	
	// Delete a booking
	@DeleteMapping("/{id}")
	public ResponseEntity<Void>delBooking (@PathVariable Long id) {
	  bookService.deleteBooking(id);
	  return ResponseEntity.noContent().build();
	}
}
