package com.adlg.apirestact.exceptions;

public class ResourceNotFoundException extends RuntimeException
{
	public ResourceNotFoundException(String message) {
		super(message);
	}
}
