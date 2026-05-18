package com.example.emp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.emp.dto.EmployeeRequestDto;
import com.example.emp.dto.EmployeeResponseDto;
import com.example.emp.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(value = "/emp/EmployeeService")
public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@GetMapping("/getAllEmployeeDetails")
	public ResponseEntity<List<EmployeeResponseDto>> getAllEmployees(){
		return ResponseEntity.ok(employeeService.getAllEmployees());
	}
	
	@GetMapping("/getEmployeeById/{id}")
	public ResponseEntity<EmployeeResponseDto> getEmployeeById(@PathVariable Long id) {
		return ResponseEntity.ok(employeeService.getEmployeeById(id));
		
	}
	
	@PostMapping("/saveEmployee")
	public ResponseEntity<EmployeeResponseDto> createEmployee(@Valid @RequestBody EmployeeRequestDto employeeRequestDto) {
		EmployeeResponseDto savedEmployee = employeeService.saveEmployee(employeeRequestDto);
		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED); 
	}
	
	@PutMapping("/updateEmployee/{id}")
	public ResponseEntity<EmployeeResponseDto> updateEmployee(@PathVariable Long id,
			                       @Valid @RequestBody EmployeeRequestDto
			                       employeeRequestDto) {
		return ResponseEntity.ok(employeeService.updateEmployee(id, employeeRequestDto));
		
	}
	
	@DeleteMapping("/deleteById/{id}")
	public ResponseEntity<String> deleteEmployeeById(@PathVariable Long id) {
		employeeService.deleteEmployeeById(id);
		return ResponseEntity.ok("Employee deleted successfully");
	}
	
	@GetMapping("/getEmployeeWithSalaryGreaterThan/{salary}")
	public ResponseEntity<List<EmployeeResponseDto>> getEmployeeWithSalaryGreaterThan(@PathVariable double salary){
		return ResponseEntity.ok(employeeService.getEmployeeWithSalaryGreaterThan(salary));
		
	}
	
	@GetMapping("/getEmployeesSortedBySalaryDesc")
	public ResponseEntity<List<EmployeeResponseDto>> getEmployeesSortedBySalaryDesc() {
		return ResponseEntity.ok(employeeService.getEmployeesSortedBySalaryDesc());
	}
	
	@GetMapping("/getHighestPaidEmployee")
	public ResponseEntity<EmployeeResponseDto> getHighestPaidEmployee(){
		return ResponseEntity.ok(employeeService.getHighestPaidEmployee());
	}
	
	@GetMapping("/getEmployeeCount")
	public ResponseEntity<Long> getEmployeeCount() {
		return ResponseEntity.ok(employeeService.getEmployeeCount()); 
	}
	
	@GetMapping("/getAllEmployeeEmailIds")
	public ResponseEntity<List<String>> getAllEmployeeEmailIds(){
		return ResponseEntity.ok(employeeService.getAllEmployeeEmailIds());
	}
	
	@GetMapping("/getLowestPaidEmployee")
	public ResponseEntity<EmployeeResponseDto> getLowestPaidEmployee(){
		return ResponseEntity.ok(employeeService.getLowestPaidEmployee());
	}
	
	@GetMapping("/getTotalSalary")
	public ResponseEntity<Double>  getTotalSalary(){
		return ResponseEntity.ok(employeeService.getTotalSalary());
	}
	
	@GetMapping("/getAverageSalary")
	public ResponseEntity<Double> getAverageSalary(){
		return ResponseEntity.ok(employeeService.getAverageSalary());
	}
	
	@GetMapping("/hasEmployeeWithSalaryGreaterThan/{salary}")
	public ResponseEntity<Boolean> hasEmployeeWithSalaryGreaterThan(@PathVariable double salary){
		return ResponseEntity.ok(employeeService.hasEmployeeWithSalaryGreaterThan(salary));
	}
	
	@GetMapping("/areAllEmployeesSalaryPositive")
	public ResponseEntity<Boolean> areAllEmployeesSalaryPositive(){
		return ResponseEntity.ok(employeeService.areAllEmployeesSalaryPositive());
	}
	
	@GetMapping("/hasNoBlankEmails")
	public ResponseEntity<Boolean> hasNoBlankEmails() {
		return ResponseEntity.ok(employeeService.hasNoBlankEmails());
	}
	
	@GetMapping("/getFirstEmployee")
	public ResponseEntity<EmployeeResponseDto> getFirstEmployee(){
		return ResponseEntity.ok(employeeService.getFirstEmployee());
	}
	
	@GetMapping("/getAnyEmployee")
	public ResponseEntity<EmployeeResponseDto> getAnyEmployee(){
		return ResponseEntity.ok(employeeService.getAnyEmployee());
	}
	
	@GetMapping("/getFirstNEmployees/{n}")
	public ResponseEntity<List<EmployeeResponseDto>> getFirstNEmployees(@PathVariable int n){
		return ResponseEntity.ok(employeeService.getFirstNEmployees(n));
	}
	
	@GetMapping("/skipFirstNEmployees/{n}")
	public ResponseEntity<List<EmployeeResponseDto>> skipFirstNEmployees(@PathVariable int n){
		return ResponseEntity.ok(employeeService.skipFirstNEmployees(n));
	}
	
	@GetMapping("/getDistinctSalaries")
	public ResponseEntity<List<Double>> getDistinctSalaries(){
		return ResponseEntity.ok(employeeService.getDistinctSalaries());
	}
	
	@GetMapping("/getTop3HighestPaidEmployees")
	public ResponseEntity<List<EmployeeResponseDto>> getTop3HighestPaidEmployees(){
		return ResponseEntity.ok(employeeService.getTop3HighestPaidEmployees());

	}
	
	@GetMapping("/getSecondHighestPaidEmployee")
	public ResponseEntity<EmployeeResponseDto> getSecondHighestPaidEmployee(){
		return ResponseEntity.ok(employeeService.getSecondHighestPaidEmployee());
	}
	
	@GetMapping("/groupEmployeesBySalary")
	public ResponseEntity<Map<Double, List<EmployeeResponseDto>>> groupEmployeesBySalary(){
		return ResponseEntity.ok(employeeService.groupEmployeesBySalary());
	}
	
	@GetMapping("/getAllEmployeeNamesAsString")
	public ResponseEntity<String> getAllEmployeeNamesAsString(){
		return ResponseEntity.ok(employeeService.getAllEmployeeNamesAsString());
	}
	
	@GetMapping("/getEmployeeEmailSalaryMap")
	public ResponseEntity<Map<String, Double>> getEmployeeEmailSalaryMap(){
		return ResponseEntity.ok(employeeService.getEmployeeEmailSalaryMap());
	}
	
	@GetMapping("/countEmployeesBySalary")
	public ResponseEntity<Map<Double, Long>> countEmployeesBySalary(){
		return ResponseEntity.ok(employeeService.countEmployeesBySalary());
		
	}
	
	@GetMapping("/, Good Morning/{salary}")
	public ResponseEntity<Map<Boolean, List<EmployeeResponseDto>>> partitionEmployeesBySalary(@PathVariable double salary){
		return ResponseEntity.ok(employeeService.partitionEmployeesBySalary(salary));
	}
	
	@GetMapping("/getDuplicateEmails")
	public ResponseEntity<List<String>> getDuplicateEmails(){
		return ResponseEntity.ok(employeeService.getDuplicateEmails());
	}
	
	@GetMapping("/getDuplicateSalaries")
	public ResponseEntity<List<Double>> getDuplicateSalaries(){
		return ResponseEntity.ok(employeeService.getDuplicateSalaries());
	}
	
	@GetMapping("/getEmployeesWithSameSalary")
	public ResponseEntity<Map<Double, List<EmployeeResponseDto>>> getEmployeesWithSameSalary(){
		return ResponseEntity.ok(employeeService.getEmployeesWithSameSalary());
	}
	
	@GetMapping("/getEmployeesWithDuplicateEmails")
	public ResponseEntity<Map<String, List<EmployeeResponseDto>>> getEmployeesWithDuplicateEmails(){
		return ResponseEntity.ok(employeeService.getEmployeesWithDuplicateEmails());
	}

}
