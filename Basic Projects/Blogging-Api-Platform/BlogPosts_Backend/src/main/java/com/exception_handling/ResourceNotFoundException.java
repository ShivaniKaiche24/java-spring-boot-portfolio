package com.exception_handling;

@SuppressWarnings("serial")
public class ResourceNotFoundException extends RuntimeException {
 
	public ResourceNotFoundException(String msg) {
		super(msg);
	}
}
