package com.jspider.employee_management_app.repository;


import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jspider.employee_management_app.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer>
{
	Optional<Employee> findByEmail(String email);//not duplicated so optionl
	
	List<Employee> findByName(String name);//duplicated so list
	
	@Query("SELECT e FROM emp301 e WHERE e.email = :email")
	public Employee findEmployeeByEmail(@Param("email") String email);
	
//	@Query(value = "SELECT * FROM product WHERE price BETWEEN :min AND :max", nativeQuery = true)
//	List<Employee> findProductInRange(@Param("min") double min, @Param("max") double max);
	
	
	@Query(value = "SELECT * FROM Employee WHERE name LIKE CONCAT(:prefix, '%')", nativeQuery = true)
	public List<Employee> findAEmployee(@Param("prefix") String prefix);
	
	@Query(value = "select * from Employee where name like ':A%' " , nativeQuery = true)
	public List<Employee> findAEmployeeStatic();	
}
