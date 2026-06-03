package com.jspider.employee_management_app.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jspider.employee_management_app.dto.EmployeeDto;
import com.jspider.employee_management_app.entity.Employee;
import com.jspider.employee_management_app.service.EmployeeService;
import com.jspider.employee_management_app.util.ResponseStructure;



@RestController
@RequestMapping("/employee")
public class EmployeeController 
{
	@Autowired
	private EmployeeService employeeService;
	
	//update
	@PutMapping("/update")
	public EmployeeDto updateEmployee(@RequestBody Employee user)
	{
		EmployeeDto user2 = employeeService.updateEmployee(user);
		
		return user2;
	}
	
	
	
	
	
	//find
	@GetMapping("/getAll")
	public ResponseEntity<?> getAllEmployee() 
	{
		ResponseStructure<List<EmployeeDto>> listOfUser = employeeService.getAllEmployee();
		
		return new ResponseEntity<>(listOfUser,HttpStatus.OK);
	}
	//-----------------------------------------------------------------------------------------
	@GetMapping("/get/{id}")
	public ResponseEntity<?> getEmployeeById(@PathVariable  int id) 
	{
	     ResponseStructure<EmployeeDto> userById = employeeService.getEmployeeById(id);
	     
	     return new ResponseEntity<>(userById,HttpStatus.OK);
	}
	//-----------------------------------------------------------------------------------------
	@GetMapping("getEmployeeByEmail")
	public ResponseEntity<?> getEmployeeByEmail(@RequestParam String email)
	{
		ResponseStructure<EmployeeDto> employeeByEmail = employeeService.getEmployeeByEmail(email);
		
		return new ResponseEntity<>(employeeByEmail,HttpStatus.OK);
	}
	//-----------------------------------------------------------------------------------------
	@GetMapping("getAllEmployeeByName")
	public ResponseEntity<?> getAllEmployeeByName(@RequestParam String prefix)
	{
		List<Employee> allEmployeeByName = employeeService.getAllEmployeeByName(prefix);
		
		return new ResponseEntity<>(allEmployeeByName,HttpStatus.OK);
	}
	
	@GetMapping("getAllEmployeeByName2")
	public ResponseEntity<?> getAllEmployeeByName2() 
	{
		List<Employee> aEmployee = employeeService.getAllEmployeeByName2();
		
		return new ResponseEntity<>(aEmployee,HttpStatus.OK);
	}
	
	
	@GetMapping("/getPage")
	public ResponseEntity<?> getByPage(@RequestParam int pageno)
	{
		Page<Employee> byPage = employeeService.getByPage(pageno);
		
		return new ResponseEntity<>(byPage,HttpStatus.OK);
	}
	//delete
	@DeleteMapping("/deleteById")
	public ResponseEntity<?> deleteUserById(@RequestParam int employeeId)
	{
		String message = employeeService.deleteUserById(employeeId);
		
		return new ResponseEntity<>(message,HttpStatus.OK);
	}
	
	
}
