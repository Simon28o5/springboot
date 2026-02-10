package com.flightbooking.Exception;

public class IdNotFoundException extends RuntimeException
{

	public IdNotFoundException(String msg) {
		super(msg);
	}
	
}
//throw new IdNotFoundException("invalid id ");