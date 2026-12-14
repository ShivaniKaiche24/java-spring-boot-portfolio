package com.app.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.app.model.ServiceBooking;

public interface ServiceBookingRepository extends JpaRepository<ServiceBooking, Long> {

	// Get vehicle service history
	List<ServiceBooking> findByVehicleNumber(String vehicle);
	
	 // Get bookings by status
	List<ServiceBooking> findBookingByStatus(String Status);
}
