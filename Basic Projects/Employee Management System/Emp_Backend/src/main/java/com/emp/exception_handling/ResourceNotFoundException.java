package com.emp.exception_handling;

@SuppressWarnings("serial")
public class ResourceNotFoundException extends RuntimeException{
	
	public ResourceNotFoundException (String mesg) {
		super(mesg);
	}

}
