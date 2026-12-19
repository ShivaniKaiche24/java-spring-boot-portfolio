package com.app.dto;
import java.time.LocalDate;

import org.hibernate.validator.constraints.Length;
import org.hibernate.validator.constraints.Range;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class EmployeeDTO {

	private Integer empId;
	
	@NotBlank(message = "First Name must be Supplied")
	@Length(min = 4 ,max=30,message="Invalid First Name length")
	private String name;
	
	@NotEmpty(message = "Last Name must be Supplied")
	private String lastName;	
	
	@Email(message = "Invalid Email")
	private String email;	
	
	@JsonProperty(access = Access.WRITE_ONLY)
	@Pattern(regexp="((?=.*\\d)(?=.*[a-z])(?=.*[#@$*]).{5,20})")	
	private String password;
	
	@NotBlank(message="department is required")	
	private String department;
	
	@NotBlank(message="work location is required")	
	private String workLocation;
	
	@Range(min=20000,max=150000,message = "Invalid Salary")
	private double salary;
	
	@Future(message = "join date must be in future")  // @Future validates whether a date or time is strictly after the current date or time. It accepts null values by default and is commonly used for appointment dates, booking dates, expiry dates and scheduled events.
	private LocalDate joinDate;
	
}
