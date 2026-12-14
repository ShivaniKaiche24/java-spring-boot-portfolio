package com.app.model;

import java.time.LocalDate;

import org.springframework.format.annotation.NumberFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Table(name="service_bookings")
@Data
public class ServiceBooking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long bookingId;
	
	@NotBlank(message = "Customer name is required")
	@Column(length=40,nullable = false)
	private String customerName;
	
	@NotBlank(message = "Customer Contact Number is required")
	@Column(length=30)
	@Pattern(regexp = "^[0-9]{10}$",message = "Contact number must contain exactly 10 digits")
	private String contactNumber;
	
	@NotBlank(message = "Vehicle number is required")
	@Column(length=50)
	private String vehicleNumber;
	
	@Column(length=50)
	private String vehicleType;
	
	@Column(length=50)
	private String serviceType;
	
	private LocalDate bookingDate;
	
	@NotNull(message = "Estimated cost is required")
	@PositiveOrZero(message = "Estimated cost cannot be negative")
	private Double estimatedCost;
	
	@Column(nullable = false,length = 40)
	private String status = "PENDING";
	
}
