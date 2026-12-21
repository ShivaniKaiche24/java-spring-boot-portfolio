package com.app.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Entity
@Table(name="events")
public class EventRegistration {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(length = 50 , nullable = false)
	private String firstName;
	
	@Column(length = 50)
	private String lastName;
	
	@Column(nullable = false)
	private String email;
	
	@Column(length = 50, nullable = false)
	private String contactNumber;
	
	//add a property specify image name/path
	@Column(length=300)
	private String imageName;
	
	@Column(length = 50)
	private String eventName;
	
	@Column(length=100,nullable = false)
	private EventType eventType;
	
	 @Column(nullable = false)
	private LocalDate eventDate;
	
	@Column(precision = 10, scale = 2)
	private BigDecimal registrationFee;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private PaymentStatus paymentStatus =PaymentStatus.PENDING;
	
	@Enumerated(EnumType.STRING)
	 @Column(nullable = false)
	private RegistrationStatus registrationStatus= RegistrationStatus.REGISTERED;
	
	@CreationTimestamp
	@Column(updatable = false)
	private LocalDateTime createdAt;
	
	
	private LocalDateTime updatedAt;
	

	
}
