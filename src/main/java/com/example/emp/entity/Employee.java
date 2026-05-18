package com.example.emp.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;


@Entity
@Table(name = "employee")
public class Employee {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@NotBlank(message = "Employee name is required")
	private String empName;
	
	@Email(message = "Please provide a valid email address")
	@NotBlank(message = "Email is required")
	@Column(unique = true)
	private String email;
	
	@Positive(message = "salaray must be greater than zero")
	private Double salary;
	
	public Employee() {
		
	}
	
	public Employee(String empName, String email, Double salary) {
		this.empName = empName;
		this.email = email;
		this.salary = salary;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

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

	public Double getSalary() {
		return salary;
	}

	public void setSalary(Double salary) {
		this.salary = salary;
	}
	
	
	

}
