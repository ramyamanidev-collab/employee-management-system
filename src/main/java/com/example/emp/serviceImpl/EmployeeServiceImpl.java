package com.example.emp.serviceImpl;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.emp.EmpolyeeManagementSystemApplication;
import com.example.emp.dto.EmployeeRequestDto;
import com.example.emp.dto.EmployeeResponseDto;
import com.example.emp.entity.Employee;
import com.example.emp.exception.DuplicateResourceException;
import com.example.emp.exception.ResourceNotFoundException;
import com.example.emp.repository.EmployeeRepository;
import com.example.emp.service.EmployeeService;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmpolyeeManagementSystemApplication empolyeeManagementSystemApplication;
	
	@Autowired
	private EmployeeRepository employeeRepository;

    EmployeeServiceImpl(EmpolyeeManagementSystemApplication empolyeeManagementSystemApplication) {
        this.empolyeeManagementSystemApplication = empolyeeManagementSystemApplication;
    }

	@Override
	public List<EmployeeResponseDto> getAllEmployees() {
		
		return employeeRepository.findAll()
		                   .stream()
		                   .map(this::mapToResponseDto)
		                   .collect(Collectors.toList());
		
	}
	
	@Override
	public EmployeeResponseDto getEmployeeById(Long id) {
		
		Employee employee = employeeRepository.findById(id)
								 .orElseThrow(() ->
										 new ResourceNotFoundException(
												 "Employee not found with id: "+ id));
		return mapToResponseDto(employee);
	}

	@Override
	public EmployeeResponseDto saveEmployee(EmployeeRequestDto employeeRequestDto) {
		
		Employee employee = mapToEntity(employeeRequestDto);
		
		employeeRepository.findByEmail(employee.getEmail())
						  .ifPresent(existing -> {
							throw new DuplicateResourceException(
									"Email already exists.");
						  });
		
		Employee savedEmployee = employeeRepository.save(employee);
		
		return mapToResponseDto(savedEmployee);
	}

	@Override
	public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto) {
		
	    // 1. Check whether employee exists
		
		Employee existingEmployee = employeeRepository.findById(id)
				                  .orElseThrow(() ->
				                   new ResourceNotFoundException(
				                		   "Employee not found with id :"+ id)
				                		  );
	    // 2. Convert Request DTO → Entity

		Employee employee = mapToEntity(employeeRequestDto);
				
	    // 3. Check duplicate email
		
		 employeeRepository.findByEmail(employee.getEmail())
         .ifPresent(existing -> {
             if (!existing.getId().equals(id)) {
                 throw new DuplicateResourceException(
                         "Email already exists");
             }
         });

		// 4. Update fields
		 
		existingEmployee.setEmpName(employee.getEmpName());
		existingEmployee.setEmail(employee.getEmail());
		existingEmployee.setSalary(employee.getSalary());
		
	    // 5. Save updated entity
		
		Employee updatedEmployee = employeeRepository.save(existingEmployee);
		
	    // 6. Convert Entity → Response DTO

		return mapToResponseDto(updatedEmployee);
	}

	@Override
	public void deleteEmployeeById(Long id) {
		
		   EmployeeResponseDto employee = getEmployeeById(id);
		   
		   employeeRepository.deleteById(employee.getId());	   
	}
	
	// Convert Request DTO → Entity
	public Employee mapToEntity(EmployeeRequestDto dto) {
		Employee employee = new Employee();
		employee.setEmail(dto.getEmail());
		employee.setEmpName(dto.getEmpName());
		employee.setSalary(dto.getSalary());
		
		return employee;
	}
	
	// Convert Entity → Response DTO
	public EmployeeResponseDto mapToResponseDto(Employee employee) {
		EmployeeResponseDto dto = new EmployeeResponseDto();
		dto.setId(employee.getId());
		dto.setEmpName(employee.getEmpName());
		dto.setEmail(employee.getEmail());
		dto.setSalary(employee.getSalary());
		
		return dto;
	}

	@Override
	public List<EmployeeResponseDto> getEmployeeWithSalaryGreaterThan(double salary) {
		
		return employeeRepository.findAll()
								 .stream()
								 .filter(employee -> employee.getSalary() > 50000)
								 .map(this::mapToResponseDto)
								 .collect(Collectors.toList());
	}

	@Override
	public List<EmployeeResponseDto> getEmployeesSortedBySalaryDesc() {
		
		return employeeRepository.findAll()
				                 .stream()
				                 .sorted(Comparator.comparing(Employee::getSalary).reversed())
				                 .map(this::mapToResponseDto)
				                 .collect(Collectors.toList());
	}

	@Override
	public EmployeeResponseDto getHighestPaidEmployee() {
		
		Employee highestPaidEmployee =  employeeRepository.findAll()
								 .stream()
								 .max(Comparator.comparing(Employee::getSalary))
								 .orElseThrow( () ->
								    new ResourceNotFoundException(
								    		"No Employees found.")
								  );
	   return mapToResponseDto(highestPaidEmployee);
	}

	@Override
	public long getEmployeeCount() {
		
		return employeeRepository.findAll()
						               .stream()
						               .count();
		
		
	}

	@Override
	public List<String> getAllEmployeeEmailIds() {
		 
		return employeeRepository.findAll()
								 .stream()
								 .map(Employee::getEmail)
								 .sorted()
								 .collect(Collectors.toList());
	}

	@Override
	public EmployeeResponseDto getLowestPaidEmployee() {
		
		Employee lowestPaidEmployee = employeeRepository.findAll()
				                 .stream()
				                 .min(Comparator.comparing(Employee::getSalary))
				                 .orElseThrow(() ->
				                     new ResourceNotFoundException(
				                    		 "Employee with minimum salaray not found.")
				                		 );
				                 
			return mapToResponseDto(lowestPaidEmployee);                 
	}

	@Override
	public double getTotalSalary() {
		
		return employeeRepository.findAll()
								 .stream()
								 .mapToDouble(Employee::getSalary)
								 .sum();
	}

	@Override
	public double getAverageSalary() {
		
		double average = employeeRepository.findAll()
				                 .stream()
				                 .mapToDouble(Employee::getSalary)
				                 .average()
				                 .orElse(0);
		return Math.round(average * 100.00) / 100.00;
	}

	@Override
	public boolean hasEmployeeWithSalaryGreaterThan(double salary) {
		boolean isPresent =  employeeRepository.findAll()
											   .stream()
											   .anyMatch(employee -> employee.getSalary() > salary);
		return isPresent;
	}

	@Override
	public boolean areAllEmployeesSalaryPositive() {
		return employeeRepository.findAll()
				   				  .stream()
				   				  .allMatch(employee -> employee.getSalary() > 0);
	}

	@Override
	public boolean hasNoBlankEmails() {
		return employeeRepository.findAll()
								 .stream()
								 .noneMatch(employee -> employee.getEmail() == null || 
								                        employee.getEmail().trim().isEmpty());

	}

	@Override
	public EmployeeResponseDto getFirstEmployee() {
		 Employee employee =  employeeRepository.findAll()
				 				   .stream()
				 				   .findFirst()
				 				   .orElseThrow( ()->
				 				      new ResourceNotFoundException(
				 				    		 "No employees found in the database.")	
				 						   );
		 return mapToResponseDto(employee);
	}

	@Override
	public EmployeeResponseDto getAnyEmployee() {
		Employee employee = employeeRepository.findAll()
				   							  .stream()
				   							  .findAny()
				   							  .orElseThrow(()->
				   							    new ResourceNotFoundException("No employees found in the database.")
				   									  );
				   							  
		return mapToResponseDto(employee);
	}

	@Override
	public List<EmployeeResponseDto> getFirstNEmployees(int n) {
		return employeeRepository.findAll()
					             .stream()
					             .limit(n)
					             .map(this::mapToResponseDto)
					             .collect(Collectors.toList());
					             
	}

	@Override
	public List<EmployeeResponseDto> skipFirstNEmployees(int n) {
		
		return employeeRepository.findAll()
	             				 .stream()
	             				 .skip(n)
	             				 .map(this::mapToResponseDto)
	             				 .collect(Collectors.toList());
	}

	@Override
	public List<Double> getDistinctSalaries() {
	    
		return employeeRepository.findAll()
				                 .stream()
				                 .map(Employee::getSalary)
				                 .distinct()
				                 .sorted()
				                 .collect(Collectors.toList());
	}

	@Override
	public List<EmployeeResponseDto> getTop3HighestPaidEmployees() {
		return employeeRepository.findAll()
                				 .stream()
                				 .sorted(Comparator.comparing(Employee::getSalary).reversed())
                				 .limit(3)
                				 .map(this::mapToResponseDto)
                				 .toList();
	}

	@Override
	public EmployeeResponseDto getSecondHighestPaidEmployee() {
		Employee employee = employeeRepository.findAll()
				                 .stream()
				                 .sorted(Comparator.comparing(Employee::getSalary).reversed())
				                 .skip(1)
				                 .findFirst()
				                 .orElseThrow(()->
				                    new ResourceNotFoundException("No employees found in the database.")
				                		 );
		return mapToResponseDto(employee);
	}

	@Override
	public Map<Double, List<EmployeeResponseDto>> groupEmployeesBySalary() {
		
		return employeeRepository.findAll()
                                 .stream()
                                 .collect(Collectors.groupingBy(
                                		  Employee::getSalary,
                                		  Collectors.mapping(
                                				  this::mapToResponseDto,
                                				  Collectors.toList())
                                		 ));
	}

	@Override
	public String getAllEmployeeNamesAsString() {
		
		return employeeRepository.findAll()
                				 .stream()
                				 .map(Employee::getEmpName)
                				 .sorted()
                				 .collect(Collectors.joining(", "));
	}

	@Override
	public Map<String, Double> getEmployeeEmailSalaryMap() {
		return employeeRepository.findAll()
				                 .stream()
				                 .sorted(Comparator.comparing(Employee::getEmail))
				                 .collect(Collectors.toMap(
				                		 Employee::getEmail, 
				                		 Employee::getSalary,
				                		 (oldValue, newValue) -> oldValue,
				                		 LinkedHashMap::new
				                		 ));
	}

	@Override
	public Map<Double, Long> countEmployeesBySalary() {
		return employeeRepository.findAll()
                				 .stream()
                				 .collect(Collectors.groupingBy(
                						 Employee::getSalary,
                						 Collectors.counting()
                						 ));
	}

	@Override
	public Map<Boolean, List<EmployeeResponseDto>> partitionEmployeesBySalary(double salary) {
		
		return employeeRepository.findAll()
				        		 .stream()
				        		 .collect(Collectors.partitioningBy(
				        				 employee -> employee.getSalary() > salary,
				        				 Collectors.mapping(
				        						 this::mapToResponseDto, 
				        						 Collectors.toList())
				        				 ));
	}

	@Override
	public List<String> getDuplicateEmails() {
		
		return employeeRepository.findAll()
		 							  .stream()
		 							  .map(Employee::getEmail)
		 							  .collect(Collectors.groupingBy(
		 									  Function.identity(),
		 									  Collectors.counting()))
		 							  .entrySet()
		 							  .stream()
		 							  .filter(entry -> entry.getValue() > 1)
		 							  .map(Map.Entry::getKey)
		 							  .collect(Collectors.toList());
	}

	@Override
	public List<Double> getDuplicateSalaries() {
		
		return employeeRepository.findAll()
				  				 .stream()
				  				 .map(Employee::getSalary)
				  				 .collect(Collectors.groupingBy(
				  						 Function.identity(),
				  						 Collectors.counting()))
				  				 .entrySet().stream()
				  				 .filter(entry -> entry.getValue() > 1)
				  				 .map(Map.Entry::getKey)
				  				 .collect(Collectors.toList());
				  				 
	}

	@Override
	public Map<Double, List<EmployeeResponseDto>> getEmployeesWithSameSalary() {
		
		return  employeeRepository.findAll()
 				                  .stream()
 				                  .collect(Collectors.groupingBy(
 				                		  Employee::getSalary,
 				                		  Collectors.mapping(this::mapToResponseDto, Collectors.toList())))
 				                  .entrySet()
 				                  .stream()
 				                  .filter(entry -> entry.getValue().size() > 1)
 				                  .collect(Collectors.toMap(
 				                		   Map.Entry::getKey, 
 				                		   Map.Entry::getValue));
 				              
	}

	@Override
	public Map<String, List<EmployeeResponseDto>> getEmployeesWithDuplicateEmails() {
				return employeeRepository.findAll()
		                  				 .stream()
		                  				 .collect(Collectors.groupingBy(
		                  						 Employee::getEmail,
		                  						 Collectors.mapping(this::mapToResponseDto, Collectors.toList())))
		                  				 .entrySet().stream()
		                  				 .filter(entry -> entry.getValue().size() > 1)
		                  				 .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
	}
	
    

}
