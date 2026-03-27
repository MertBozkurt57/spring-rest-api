package com.mertbozkurt.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.mertbozkurt.model.Employee;
import com.mertbozkurt.model.UpdateEmployeeRequest;
import com.mertbozkurt.repository.EmployeeRepository;


@Service
public class EmployeeService {


	
	@Autowired
	private EmployeeRepository employeeRepository;

   

	public List<Employee> getAllEmployeeList(){
		return employeeRepository.getAllEmployeeList(); 
		
	}
	
	public Employee getEmployeeById(String id) {
		return employeeRepository.getEmployeebyId(id);
	}
	
	public List<Employee> getEmployeeWithParams(String firstName, String lastName) {
		return employeeRepository.getEmployeeWithParams(firstName, lastName);
	}
	
	public Employee saveEmployee(Employee newEmployee){
		return employeeRepository.saveEmployee(newEmployee);
		
	}
	
	public boolean deleteEmployee(String id) {
		return employeeRepository.deleteEmployee(id);
	}
	public Employee updaEmployee(String id, UpdateEmployeeRequest request) {
		return  employeeRepository.updateEmployee(id, request);
	}
}
