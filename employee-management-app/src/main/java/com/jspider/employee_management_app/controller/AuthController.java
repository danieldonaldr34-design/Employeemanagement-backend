package com.jspider.employee_management_app.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jspider.employee_management_app.dto.LoginRequest;
import com.jspider.employee_management_app.dto.EmployeeDto;
import com.jspider.employee_management_app.entity.Employee;
import com.jspider.employee_management_app.service.EmployeeService;
//import com.jspider.user_app2.entity.User;
import com.jspider.employee_management_app.util.ResponseStructure;

import jakarta.validation.Valid;

//registration and login in auth controller it will use Employee repository so use existing service

@RestController
@RequestMapping("/auth")
public class AuthController 
{
	@Autowired
	private EmployeeService employeeService;
	
	//structure of 
	@GetMapping("/getStructure")
	public Employee getStructure() 
	{
		return new Employee();
	}
	
	//insert
	@PostMapping("/registerEmployee")
	public ResponseEntity<?> registerEmployee(@Valid @RequestBody Employee employee , int departmentId)
	{
		ResponseStructure<EmployeeDto> employee2 = employeeService.registerEmployee(employee);
		return new ResponseEntity<>(employee2,HttpStatus.CREATED);
	}
	//login
	@PostMapping("/login")
	public ResponseEntity<?> loginEmployee(@RequestBody LoginRequest loginRequest )
	{
		ResponseStructure<Employee> loginUser = employeeService.loginEmployee(loginRequest.getEmail(),loginRequest.getPassword());
		
	     return new ResponseEntity<>(loginUser,HttpStatus.OK);
	}
}
