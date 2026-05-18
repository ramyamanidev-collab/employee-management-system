package com.example.emp.service;

import java.util.List;
import java.util.Map;

import org.jspecify.annotations.Nullable;

import com.example.emp.dto.EmployeeRequestDto;
import com.example.emp.dto.EmployeeResponseDto;

public interface EmployeeService {
	
	List<EmployeeResponseDto> getAllEmployees();
	
	EmployeeResponseDto getEmployeeById(Long id);

	EmployeeResponseDto saveEmployee(EmployeeRequestDto employeeRequestDto);

	EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto);

	void deleteEmployeeById(Long id);
	
	List<EmployeeResponseDto> getEmployeeWithSalaryGreaterThan(double salary);

	List<EmployeeResponseDto> getEmployeesSortedBySalaryDesc();
	
	EmployeeResponseDto getHighestPaidEmployee();
	
	long getEmployeeCount();

	List<String> getAllEmployeeEmailIds();

	EmployeeResponseDto getLowestPaidEmployee();
	
	double getTotalSalary();

	double getAverageSalary();

	boolean hasEmployeeWithSalaryGreaterThan(double salary);
	
	boolean areAllEmployeesSalaryPositive();
	
	boolean hasNoBlankEmails();
	
	EmployeeResponseDto getFirstEmployee();
	
	EmployeeResponseDto getAnyEmployee();

	List<EmployeeResponseDto> getFirstNEmployees(int n);
	
	List<EmployeeResponseDto> skipFirstNEmployees(int n);
	
	List<Double> getDistinctSalaries();
	
	List<EmployeeResponseDto> getTop3HighestPaidEmployees();
	
	EmployeeResponseDto getSecondHighestPaidEmployee();

	Map<Double, List<EmployeeResponseDto>> groupEmployeesBySalary();
	
	String getAllEmployeeNamesAsString();
	
	Map<String, Double> getEmployeeEmailSalaryMap();
	
	Map<Double, Long> countEmployeesBySalary();
	
	Map<Boolean, List<EmployeeResponseDto>> partitionEmployeesBySalary(double salary);
	
	List<String> getDuplicateEmails();

	List<Double> getDuplicateSalaries();
	
	Map<Double, List<EmployeeResponseDto>> getEmployeesWithSameSalary();
	
	Map<String, List<EmployeeResponseDto>> getEmployeesWithDuplicateEmails();
	
}
