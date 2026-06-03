package com.jspider.employee_management_app.dto;

import lombok.Data;

@Data
public class EmployeeDto 
{
	private int employeeId;
	private String name;
	private String email;
	private long contact;
	private long salary;
}
