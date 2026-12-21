package com.app.service;

import java.io.IOException;
import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.app.dto.EventRequestDTO;
import com.app.dto.EventResponseDTO;
import com.app.model.PaymentStatus;
import com.app.model.RegistrationStatus;

public interface IEventResgistration {

	// add new participant 
	EventResponseDTO addParticipant(EventRequestDTO requestdto);
	
	// get all participant
	List<EventResponseDTO> getAllParticipant();
		
	// get Participant by ID
	EventResponseDTO getById(Integer id);
	
	// Update Registration
	EventResponseDTO updateParticipant(EventRequestDTO requestdto , Integer id);
	
	// Delete registration
	String deleteParticipantById(Integer id);
	
	// update payment status
	EventResponseDTO updatePaymentStatus(Integer id, PaymentStatus paymentStatus);
	
	// update Registration status
		EventResponseDTO updateRegistrationStatus(Integer id, RegistrationStatus regStatus );

	// update Participant Image	
	  String updateImage(Integer id, MultipartFile imageData) throws IOException;
	  
	// Downloading the image   
	  byte[] downloadImage(Integer id) throws IOException;
}
