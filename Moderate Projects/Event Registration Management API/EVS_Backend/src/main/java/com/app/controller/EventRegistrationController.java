package com.app.controller;


import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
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
import org.springframework.web.multipart.MultipartFile;

import com.app.dto.EventRequestDTO;
import com.app.dto.EventResponseDTO;
import com.app.model.PaymentStatus;
import com.app.model.RegistrationStatus;
import com.app.service.EventRegisrtrationImpl;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/registrations")

public class EventRegistrationController {

	@Autowired
	private EventRegisrtrationImpl eventService;
	
	// Register Participants
	@PostMapping
	public ResponseEntity<EventResponseDTO> registerParticipant(@Valid @RequestBody EventRequestDTO reqdto){
		return ResponseEntity.status(HttpStatus.CREATED).body(eventService.addParticipant(reqdto));
	}
	
	// 	Get all registrations
	@GetMapping
	public ResponseEntity<List<EventResponseDTO>> allparticipants(){
		return ResponseEntity.ok(eventService.getAllParticipant());
	}
	
	// Get registration by ID
	@GetMapping("/{id}")
	public ResponseEntity<EventResponseDTO> getParticipantById(@PathVariable Integer id){
		return ResponseEntity.ok(eventService.getById(id));
	}
	
	// Update Participant details
	@PutMapping("/{id}")
	public ResponseEntity<EventResponseDTO> updateParticipantDetails(@RequestBody EventRequestDTO reqdto,@PathVariable Integer id){
		return ResponseEntity.ok(eventService.updateParticipant(reqdto, id));
	}
	
	// Update payment status
	@PatchMapping("/{id}/payment")
	public ResponseEntity<EventResponseDTO> updatePayStatus(@PathVariable Integer id,@RequestParam("payment") PaymentStatus paystatus){
		return ResponseEntity.ok(eventService.updatePaymentStatus(id, paystatus));
	}
	
	//Delete Participant 
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteRegistration(@PathVariable Integer id){
		return ResponseEntity.ok(eventService.deleteParticipantById(id));
	}
	
	// Update registration status
	@PatchMapping("/{id}/status")
	public ResponseEntity<EventResponseDTO> updateParticipantRegistrationStatus(@PathVariable Integer id , @RequestParam("status") RegistrationStatus registrationStatus){
		return ResponseEntity.ok(eventService.updateRegistrationStatus(id, registrationStatus));
	}
	
	// Update Participant Image
	@PutMapping("/{id}/image")
	public ResponseEntity<?> updateParticipantImage(@PathVariable Integer id , @RequestParam("image") MultipartFile imageData) throws IOException{
		return ResponseEntity.ok(eventService.updateImage(id,imageData));
	}
	
	// Download Participant Image
	@GetMapping("/{id}/image")
	public ResponseEntity<byte[]> downloadParticipantImage(@PathVariable Integer id) throws IOException {
		return ResponseEntity.ok().contentType(MediaType.APPLICATION_OCTET_STREAM).body(eventService.downloadImage(id));
	}
}
