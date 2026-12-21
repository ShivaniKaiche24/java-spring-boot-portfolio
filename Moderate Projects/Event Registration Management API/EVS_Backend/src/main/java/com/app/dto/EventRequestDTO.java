package com.app.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import org.hibernate.validator.constraints.Range;
import com.app.model.EventType;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class EventRequestDTO {

	
	
	private Integer id;
	
	@NotBlank(message = "First name is required")
	
	private String firstName;
	
	@NotBlank(message = "Last name is required")
	
	private String lastName;
	
	@NotBlank
	@Email(message = "Please provide a valid email address" )
	private String email;
	
	
    @Pattern(regexp = "^(?:\\+91|0)?[6-9]\\d{9}$",
	        message = "Enter a valid 10-digit Indian mobile number")
	private String contactNumber;
	
	@NotBlank
	private String eventName;
	
	
	private EventType eventType;
	
	
	@FutureOrPresent
	private LocalDate eventDate;
	
	@PositiveOrZero(message = "Registration fee cannot be negative")
	private BigDecimal registrationFee;
	
	
	
}
