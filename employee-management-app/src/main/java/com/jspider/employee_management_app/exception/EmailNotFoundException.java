package com.jspider.employee_management_app.exception;

public class EmailNotFoundException extends RuntimeException
{
	public EmailNotFoundException(String message)
	{
		super(message);
	}
	
	public EmailNotFoundException()
	{
		super();
	}
	
	@Override
	public String getMessage() 
	{
		return "Email does not Exist create Account first";
	}
}
