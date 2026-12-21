package com.app.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import com.app.model.EventType;
import com.app.model.PaymentStatus;
import com.app.model.RegistrationStatus;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class EventResponseDTO {

	private Integer id;
	
	private String firstName;
	
	private String lastName;
	
	private String email;
	
	private String contactNumber;
	
	private String imageName;
	
	private String eventName;
	
	private EventType eventType;
	
	private LocalDate eventDate;
	
	private BigDecimal registrationFee;
	
	private PaymentStatus paymentStatus =PaymentStatus.PENDING;
	
	private RegistrationStatus registrationStatus= RegistrationStatus.REGISTERED;
	
	private LocalDateTime createdAt;
	
	private LocalDateTime updatedAt;
	
	
}
