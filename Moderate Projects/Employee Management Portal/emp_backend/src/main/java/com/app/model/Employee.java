package com.app.model;
import java.time.LocalDate;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name="emps")
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer empId;
	
	
	@Column(length = 30)
	private String name;
	
	
	@Column(length = 30)
	private String lastName;
	
	
	@Column(length = 50)
	private String email;
	
	
	@Column(length = 50)
	private String password;
	
	
	@Column(length = 50)
	private String department;
	
	
	@Column(length = 50)
	private String workLocation;
	
	
	private double salary;
	
 	private LocalDate joinDate;
	
}
