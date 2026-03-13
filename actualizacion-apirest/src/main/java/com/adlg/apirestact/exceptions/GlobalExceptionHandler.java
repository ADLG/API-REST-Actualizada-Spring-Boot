package com.adlg.apirestact.exceptions;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler
{
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleResourceNotFoundException(ResourceNotFoundException resourceNotFoundException)
	{
		ErrorResponse errorResponse = new ErrorResponse(resourceNotFoundException.getMessage(), HttpStatus.NOT_FOUND.value(), "Resource not found");
		return new ResponseEntity<>(errorResponse,HttpStatus.NOT_FOUND);
	}
	
	@ExceptionHandler(BadRequestException.class)
	public ResponseEntity<ErrorResponse> handleBadRequestException(BadRequestException badRequestException)
	{
		ErrorResponse errorResponse = new ErrorResponse(badRequestException.getMessage(), HttpStatus.BAD_REQUEST.value(), "Bad Request");
		return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ErrorResponse> handleValidationException(MethodArgumentNotValidException methodArgumentNotValidException)
	{
		Map<String, String> errors = new HashMap<>();
		methodArgumentNotValidException.getBindingResult().getFieldErrors()
			.forEach(error -> errors.put(error.getField(), error.getDefaultMessage()));
		String errorMessage = "Validation error in fields"+String.join(", ", errors.keySet());
		
		ErrorResponse errorResponse = new ErrorResponse(errorMessage, HttpStatus.BAD_REQUEST.value(), "Error validation");
		return new ResponseEntity<>(errorResponse,HttpStatus.BAD_REQUEST);
	}
}
