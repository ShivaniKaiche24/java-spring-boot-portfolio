package com.app.model;

import java.time.LocalDateTime;

import org.springframework.format.annotation.NumberFormat;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Entity
@Table(name="customers")
@Setter
@Getter
@ToString
@EqualsAndHashCode
@NoArgsConstructor

public class Customer {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false,length=100)
	private String name;
	@NumberFormat
	private String number;
	@Email
	private String email;
	
	private ContactMethod preferredContactMethod;
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	public Customer(Long id , String name,String number , String email ,ContactMethod preferredContactMethod , LocalDateTime createdAt) {
		this.id=id;
		this.name=name;
		this.email=email;
		this.number=number;
		this.preferredContactMethod=preferredContactMethod;
		this.createdAt=createdAt.now();
	}
	

}
