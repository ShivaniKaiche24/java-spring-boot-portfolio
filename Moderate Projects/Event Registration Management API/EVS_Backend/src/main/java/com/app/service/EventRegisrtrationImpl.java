package com.app.service;


import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.util.List;


import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.app.dto.EventRequestDTO;
import com.app.dto.EventResponseDTO;
import com.app.exception_handling.ResourceNotFoundException;
import com.app.model.EventRegistration;
import com.app.model.PaymentStatus;
import com.app.model.RegistrationStatus;
import com.app.repository.EventRegistrationRepository;

@Service
@Transactional
public class EventRegisrtrationImpl implements IEventResgistration {

	@Autowired
	private EventRegistrationRepository eventRepo;
	
	@Autowired
	private ModelMapper mapper;
	
	@Value("${file.upload.location}")
	private String folderName;
	
	@Override
	public EventResponseDTO addParticipant(EventRequestDTO requestdto) {
		// DTO(Request)----> entity
		EventRegistration event = mapper.map(requestdto,EventRegistration.class );
		event.setUpdatedAt(null);
		// Entity--->DTO(Response)
		EventRegistration savedEvent=eventRepo.save(event);
		return mapper.map(savedEvent, EventResponseDTO.class);
	}



	@Override
	public List<EventResponseDTO> getAllParticipant() {
		
		return eventRepo.findAll()
				.stream()
				.map(event->mapper.map(event, EventResponseDTO.class))
				.toList();
	}



	@Override
	public EventResponseDTO getById(Integer id) {
		
		EventRegistration event=eventRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException ("Invalid Participant Id :"+id));
		return mapper.map(event, EventResponseDTO.class);
	}



	@Override
	public EventResponseDTO updateParticipant(EventRequestDTO requestdto, Integer id) {
		
		EventRegistration event=eventRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException ("Invalid Participant Id :"+id));
		
		event.setFirstName(requestdto.getFirstName());
		event.setLastName(requestdto.getLastName());
		event.setContactNumber(requestdto.getContactNumber());
		event.setEmail(requestdto.getEmail());
		event.setEventDate(requestdto.getEventDate());
		event.setEventName(requestdto.getEventName());
		event.setEventType(requestdto.getEventType());
		event.setRegistrationFee(requestdto.getRegistrationFee());
		event.setImageName(folderName);
		event.setUpdatedAt(LocalDateTime.now());
		
		// Entity ---> DTO 
		EventRegistration updateEvent=eventRepo.save(event);
		return mapper.map(updateEvent, EventResponseDTO.class);
	}



	@Override
	public EventResponseDTO updatePaymentStatus(Integer id, PaymentStatus paymentStatus) {
		EventRegistration event= eventRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invalid Participant Id : "+ id));
		
		event.setPaymentStatus(paymentStatus);
		// Update timestamp
	    event.setUpdatedAt(LocalDateTime.now());

		
		EventRegistration updateEvent=eventRepo.save(event);
		return mapper.map(updateEvent, EventResponseDTO.class);
	}



	@Override
	public String deleteParticipantById(Integer id) {
		String msg= "";
		EventRegistration event = eventRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invalid Participant Id : "+ id));
		if(event.getId().equals(id)) {
			eventRepo.deleteById(id);
			return msg="Deletion Successful !!!!!!!!!!!";
		}
		
		return msg="Deletion Unsuccessful , Invalid Participant ID : "+id;
	}



	@Override
	public EventResponseDTO updateRegistrationStatus(Integer id, RegistrationStatus regStatus) {
		
		EventRegistration event= eventRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invalid Participant Id : "+ id));
		
		event.setRegistrationStatus(regStatus);
		event.setUpdatedAt(LocalDateTime.now());
		
		EventRegistration updEvent= eventRepo.save(event);
		
		return mapper.map(updEvent, EventResponseDTO.class);
	}



	@Override
	public String updateImage(Integer id, MultipartFile imageData) throws IOException {
		// find participant
		EventRegistration event= eventRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invalid Participant Id : "+ id));
		
		// check if image is empty
		if(imageData.isEmpty()) {
			throw new IllegalArgumentException("Image is Empty");
		}
		
		// Generate image name
		String imageName=id+"_" +
		new File(imageData.getOriginalFilename()).getName();
		
		// Create destination file
		File file = new File(folderName,imageName);
		
		// Save image in folder
		imageData.transferTo(file.getAbsoluteFile());
		
		// update entity
		event.setImageName(imageName);
		event.setUpdatedAt(LocalDateTime.now());
		
		// save into database
		eventRepo.save(event);
		return "Image Saved Successfully";
	}



	@Override
	public byte[] downloadImage(Integer id) throws IOException {
		
		// find participant
				EventRegistration event= eventRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Invalid Participant Id : "+ id));
				
		// check whether participant has uploaded an image		
				if(event.getImageName()== null) {
					throw new ResourceNotFoundException("Image is not Uploaded");
				}
				
	   //  get image location			
			   File file = new File(folderName,event.getImageName());
					   
		// check whether image exists	   
			   if(!file.exists()) {
				   throw new ResourceNotFoundException("Image not Found");
			   }
			   
			// Read and return image   
		return Files.readAllBytes(file.toPath());
	}


  

}
