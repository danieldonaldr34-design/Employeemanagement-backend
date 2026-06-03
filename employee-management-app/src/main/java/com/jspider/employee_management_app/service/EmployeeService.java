package com.jspider.employee_management_app.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.jspider.employee_management_app.dao.EmployeeDao;
import com.jspider.employee_management_app.dto.EmployeeDto;

import com.jspider.employee_management_app.entity.Employee;

import com.jspider.employee_management_app.util.ResponseStructure;

import jakarta.validation.Valid;

@Service
public class EmployeeService 
{
	@Autowired
	private EmployeeDao employeeDao;
	
	
	@Autowired
	private ModelMapper mapper;
	
	public String deleteUserById(int employeeId) 
	{
		employeeDao.deleteUserById(employeeId);
		
		return "employee has been deleted";
	}

//	public ResponseStructure<List<ResponseEmployeeDto>> getAllEmployee() 
//	{
//		List<Employee> allEmployee = employeeDao.getAllEmployee();
//		 
//
//		List<ResponseEmployeeDto> allEmployee2 = new ArrayList<ResponseEmployeeDto>();
//		
//		
//		
//		for(Employee employee : allEmployee)
//		{
////			 ResponseEmployeeDto dto = new ResponseEmployeeDto();
//			 
//
////		        dto.setEmployeeId(employee.getEmployeeId());;
////		        dto.setName(employee.getName());
////		        dto.setEmail(employee.getEmail());
////		        dto.setContact(employee.getContact());
//		                 //OR
//			    ResponseEmployeeDto map = mapper.map(allEmployee, ResponseEmployeeDto.class);
//		        allEmployee2.add(map);
//		}
//		
//		ResponseStructure<List<ResponseEmployeeDto>> structure = new ResponseStructure<List<ResponseEmployeeDto>>();
//		structure.setData(allEmployee2);
//		structure.setTimeStamp(LocalDateTime.now());
//		structure.setMessage("Employee registered successfully");
//		structure.setStatusCode(201);
//		return structure;
//		
//	}
	
	public ResponseStructure<List<EmployeeDto>> getAllEmployee() {
	    // 1. Fetch raw data from DB
	    List<Employee> allEmployees = employeeDao.getAllEmployee();

	    // 2. Prepare the list for DTOs
	    List<EmployeeDto> dtoList = new ArrayList<>();

	    // 3. Loop and Map correctly
	    for (Employee emp : allEmployees) 
	    {
	        // Map the INDIVIDUAL 'emp', not the 'allEmployees' list
	        EmployeeDto dto = mapper.map(emp, EmployeeDto.class);
	        dtoList.add(dto);
	    }

	    // 4. Wrap in your ResponseStructure
	    ResponseStructure<List<EmployeeDto>> structure = new ResponseStructure<>();
	    structure.setData(dtoList);
	    structure.setTimeStamp(LocalDateTime.now());
	    structure.setMessage("Data fetched successfully");
	    structure.setStatusCode(200); // 200 is for GET, 201 is for POST

	    return structure;
	}

	public ResponseStructure<EmployeeDto> getEmployeeById(int id) 
	{
		Optional<Employee> employeeById = employeeDao.getEmployeeById(id);
		
		Employee employee = employeeById.get();
		EmployeeDto respo = new EmployeeDto();
		
		respo.setName(employee.getName());
		respo.setEmployeeId(employee.getEmployeeId());
		respo.setContact(employee.getContact());
		respo.setEmail(employee.getEmail());
		respo.setSalary(employee.getSalary());
		
		
		ResponseStructure<EmployeeDto> structure = new ResponseStructure<>();
		structure.setData(respo);
		structure.setTimeStamp(LocalDateTime.now());
		structure.setMessage("Employee registered successfully");
		structure.setStatusCode(201);
		
		return structure;
	}

	public ResponseStructure<EmployeeDto> getEmployeeByEmail(String email) 
	{
		Employee employeeByEmail = employeeDao.getEmployeeByEmail(email);
		
        EmployeeDto responseEmployeeDto = mapper.map(employeeByEmail, EmployeeDto.class);
		
		ResponseStructure<EmployeeDto> structure = new ResponseStructure();
		
		structure.setData(responseEmployeeDto);
		structure.setMessage("successfully done");
		structure.setStatusCode(201);
		structure.setTimeStamp(LocalDateTime.now());
		
		return structure;
	}

	public EmployeeDto updateEmployee(Employee user) 
	{
		Employee updateEmployee = employeeDao.updateEmployee(user);
		
		EmployeeDto map = mapper.map(updateEmployee, EmployeeDto.class);
		
		ResponseStructure<EmployeeDto> structure = new ResponseStructure<EmployeeDto>();
		
		structure.setData(map);
		structure.setTimeStamp(LocalDateTime.now());
		structure.setStatusCode(201);
		structure.setMessage("Employee has been updated");
		
		return map;
	}

	public ResponseStructure<Employee> loginEmployee(String email, String password) 
	{
		Employee login = employeeDao.loginEmployee(email,password);
		
		EmployeeDto map = mapper.map(login, EmployeeDto.class);
		
		ResponseStructure<Employee> structure = new ResponseStructure<>();
		
		structure.setData(login);
		structure.setTimeStamp(LocalDateTime.now());
		structure.setMessage("Employee registered successfully");
		structure.setStatusCode(201);
		
		return structure;
	}

	public List<Employee> getAllEmployeeByName(String prefix) 
	{
		List<Employee> allEmployeeByName = employeeDao.getAllEmployeeByName(prefix);
		
	    
		return allEmployeeByName;	
	}
	
	public List<Employee> getAllEmployeeByName2() 
	{
		List<Employee> aEmployee = employeeDao.getAllEmployeeByName2();
		
		return aEmployee;
	}

	public Page<Employee> getByPage(int pageno) 
	{
		Page<Employee> pages = employeeDao.getByPage(pageno);
		
		return pages;
	}

	public ResponseStructure<EmployeeDto> registerEmployee(@Valid Employee employee)
	{
		Employee registerEmployee = employeeDao.registerEmployee(employee);

		EmployeeDto map = mapper.map(registerEmployee, EmployeeDto.class);

		ResponseStructure<EmployeeDto> structure = new ResponseStructure<>();

		structure.setData(map);
		structure.setTimeStamp(LocalDateTime.now());
		structure.setMessage("Employee registered successfully");
		structure.setStatusCode(201);

		return structure;
		
	}

}
