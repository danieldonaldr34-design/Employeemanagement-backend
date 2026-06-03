package com.jspider.employee_management_app.dao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;


import com.jspider.employee_management_app.entity.Employee;
import com.jspider.employee_management_app.exception.EmailNotFoundException;
import com.jspider.employee_management_app.repository.EmployeeRepository;
import com.jspider.employee_management_app.util.ResponseStructure;

@Repository
public class EmployeeDao
{

	@Autowired
	private EmployeeRepository repo;
	
	
	
	public Employee registerEmployee(Employee employee) 
	{
		Employee employee2 = repo.save(employee);
		return employee2;
	}


	public void deleteUserById(int employeeId) 
	{
		repo.deleteById(employeeId);
	}


	public List<Employee> getAllEmployee() 
	{
		List<Employee> allEmployee = repo.findAll();
		
		
		return allEmployee;
		
		
	}


	public Optional<Employee> getEmployeeById(int id) 
	{
		Optional<Employee> optional = repo.findById(id);
		
		return optional;
	}


	public Employee getEmployeeByEmail(String email) 
	{
		Employee employeeByEmail = repo.findEmployeeByEmail(email);
		
		return employeeByEmail;
	}


	public Employee updateEmployee(Employee user)
	{
	    Employee existing = repo.findEmployeeByEmail(user.getEmail());

	    if(existing != null)
	    {
	        // update fields one by one
	        existing.setName(user.getName());
	        existing.setPassword(user.getPassword());
	        existing.setContact(user.getContact());

	        return repo.save(existing);
	    }
	    else
	    {
	        throw new IllegalArgumentException("Employee not found with email");
	    }
	}


	public Employee loginEmployee(String email, String password) {

		Employee employee = repo.findEmployeeByEmail(email);

	    if (employee == null) 
	    {
	        // 👉 No user found with this email
	        throw new EmailNotFoundException("User not found");
	    }
	    else
	    {
	    	 // 🔐 STEP 3: VALIDATE PASSWORD
		    if (!employee.getPassword().equals(password)) 
		    {
		        // 👉 Password does NOT match
		        throw new IllegalArgumentException("Invalid password");
		    }
		    else
		    {
		      	return employee;
		    }
	    }
	    
	    
	  
	    // Email correct → Password correct → SUCCESS
	}


	public List<Employee> getAllEmployeeByName(String prefix) 
	{
		List<Employee> aEmployee = repo.findAEmployee(prefix);
		return aEmployee;
	}
	
	public List<Employee> getAllEmployeeByName2() 
	{
		List<Employee> aEmployee = repo.findAEmployeeStatic();
		return aEmployee;
	}


	public Page<Employee> getByPage(int pageno) 
	{
		PageRequest pageRequest = PageRequest.of(pageno, 2);
		Page<Employee> pages = repo.findAll(pageRequest);
		return pages;
	}


	
	
}
