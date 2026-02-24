package com.example.education.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class EmployeeNotFountException extends RuntimeException {
	
	public EmployeeNotFountException(String message) {
		super(message);
	}

}
