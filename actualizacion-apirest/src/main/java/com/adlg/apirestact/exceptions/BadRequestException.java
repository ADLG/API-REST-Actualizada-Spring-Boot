package com.adlg.apirestact.exceptions;

public class BadRequestException extends RuntimeException{
	public BadRequestException(String message) {
        super(message);
    }
}
