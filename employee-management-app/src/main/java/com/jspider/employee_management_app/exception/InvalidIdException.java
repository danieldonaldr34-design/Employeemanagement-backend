package com.jspider.employee_management_app.exception;

public class InvalidIdException extends RuntimeException
{
	public InvalidIdException(String message)
	{
		super(message);
	}
	
	public InvalidIdException()
	{
		super();
	}
	
	@Override
	public String getMessage() 
	{
		return "Id is not present register new id";
	}
}
