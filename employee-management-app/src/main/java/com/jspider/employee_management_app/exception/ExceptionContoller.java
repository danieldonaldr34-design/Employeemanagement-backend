package com.jspider.employee_management_app.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;

@RestControllerAdvice
public class ExceptionContoller 
{
	@ExceptionHandler(value = IllegalArgumentException.class)
	public ResponseEntity<?> illegalArgException(IllegalArgumentException e , HttpServletRequest req)//or Exception like generalization
	{
		APIError apiError = new APIError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setError(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
		apiError.setMessage(e.getMessage());
		apiError.setPath(req.getRequestURI());
		apiError.setStatus(HttpStatus.BAD_REQUEST.value());
		
		return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(value = EmailNotFoundException.class)
	public ResponseEntity<?> EmailNotFoundException(EmailNotFoundException e , HttpServletRequest req)//or Exception like generalization
	{
		APIError apiError = new APIError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setError(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
		apiError.setMessage(e.getMessage());
		apiError.setPath(req.getRequestURI());
		apiError.setStatus(HttpStatus.BAD_REQUEST.value());
		
		return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(value = InvalidIdException.class)
	public ResponseEntity<?> InvalidIdException(InvalidIdException e , HttpServletRequest req)//or Exception like generalization
	{
		APIError apiError = new APIError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setError(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
		apiError.setMessage("Provide the valid Id");
		apiError.setPath(req.getRequestURI());
		apiError.setStatus(HttpStatus.BAD_REQUEST.value());
		
		return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(value = InvalidPasswordException.class)
	public ResponseEntity<?> InvalidPasswordException(InvalidPasswordException e , HttpServletRequest req)//or Exception like generalization
	{
		APIError apiError = new APIError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setError(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
		apiError.setMessage("this is invalid passwore");
		apiError.setPath(req.getRequestURI());
		apiError.setStatus(HttpStatus.BAD_REQUEST.value());
		
		return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
	}
	
	@ExceptionHandler(value = ConstraintViolationException.class)
	public ResponseEntity<?> ConstraintViolation(ConstraintViolationException e , HttpServletRequest req)//or Exception like generalization
	{
		APIError apiError = new APIError();
		apiError.setTimeStamp(LocalDateTime.now());
		apiError.setError(HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
		apiError.setMessage("You are voilating the constraints ");
		apiError.setPath(req.getRequestURI());
		apiError.setStatus(HttpStatus.BAD_REQUEST.value());
		
		return new ResponseEntity<>(apiError,HttpStatus.INTERNAL_SERVER_ERROR);
	}
}
