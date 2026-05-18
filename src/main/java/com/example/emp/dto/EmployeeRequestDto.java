package com.example.emp.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class EmployeeRequestDto {
	
	@NotBlank(message = "Employee name is required.")
	private String empName;
	
	@Email(message = "Please provide a valid email address.")
	@NotBlank(message = "Email is required.")
	private String email;
	
	@Positive(message = "salary must be greater than zero.")
	private double salary;

	// Getters and Setters
	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}
	

}
