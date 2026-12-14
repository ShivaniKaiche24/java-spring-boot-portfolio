package com.app.expection_handling;

public class ResourceNotFoundException extends RuntimeException {

	
public ResourceNotFoundException(String msg) {
	super(msg);
}
}
