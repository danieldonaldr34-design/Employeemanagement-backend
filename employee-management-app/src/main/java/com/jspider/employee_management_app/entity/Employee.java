package com.jspider.employee_management_app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonProperty.Access;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Entity(name = "emp301")
public class Employee 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int employeeId;
	
	@NotBlank
//	rejects null and whitespace-only
	@Size(min=2, max=60)
//	practical length bounds
	@Pattern(regexp="^[a-zA-Z '-]+$")
	private String name;
	
	@NotBlank
	@Email
	@Size(max=254)
	private String email;
	
	@NotBlank(message = "Name must not be empty or null or Blank space")
	@Pattern(regexp = "[a-zA-Z.@#$0-9]*$")
	@Size(min=8, max=16)
	private String password;
	private String hiredate;
	private String designation;
	
	
	private int managerId;
	
	@Positive
	@PositiveOrZero
	private long contact;
	
	@Positive
	@Min(value = 10)
	@Max(value = 100000)
	private long salary;
	
	private Integer commission;
	
}
