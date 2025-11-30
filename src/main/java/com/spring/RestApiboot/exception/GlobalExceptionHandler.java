package com.spring.RestApiboot.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.spring.RestApiboot.Dto.ErrorDto;

public class GlobalExceptionHandler {
	@ExceptionHandler(DataExistsException.class)
	@ResponseStatus(value= HttpStatus.CONFLICT)
public ErrorDto handle1(DataExistsException exception) {
		return new ErrorDto(exception.getMessage());
		
	}
	
	@ExceptionHandler(DataNotFoundException.class)
	@ResponseStatus(value= HttpStatus.NOT_FOUND)
public ErrorDto handle(DataExistsException exception) {
		return new ErrorDto(exception.getMessage());
		
	}
}
