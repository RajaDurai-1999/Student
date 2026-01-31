  package com.studentdetails.StudentException;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(AgeNotValidException.class)
public ResponseEntity<Object>IdNot (AgeNotValidException ae) {
	return new ResponseEntity<>(ae.getMessage(),HttpStatus.NOT_FOUND);
}
}
