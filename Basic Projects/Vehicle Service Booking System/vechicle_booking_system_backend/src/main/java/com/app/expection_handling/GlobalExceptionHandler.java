package com.app.expection_handling;

import java.util.Map;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
// ResponseEntityExceptionHandler => a base class for handleling method argument not valid type on exc
public class GlobalExceptionHandler  extends ResponseEntityExceptionHandler {

	// MethodArgumentNotValidException Handler
	@Override
	protected  ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
			HttpHeaders headers, HttpStatusCode status, WebRequest request) {
		Map<String,String> errorMap =ex.getFieldErrors().stream().collect(Collectors.toMap(FieldError::getField, (FieldError::getDefaultMessage)));
		//  return ---> ResponseEntity -- status: 400,Body : amp of field name and error msg
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMap) ;
	}

	
	// ResourceNotFoundException Handler
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<String> handleResourceNotFound(
			ResourceNotFoundException e) {
		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(e.getMessage());
	}
	
	// RuntimeException Handler
		@ExceptionHandler(RuntimeException.class)
		public ResponseEntity<String> handleRuntimeException(RuntimeException e){
		  System.out.println("in run time Exc handler");
		  return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Error :" + e.getMessage());
		}
	
}
