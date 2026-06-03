package com.jspider.employee_management_app.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class EmployeeConfiguration 
{
	@Bean
	public ModelMapper getModelmapperObject()
	{
		return new ModelMapper();
	}
	
}
