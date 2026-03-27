package com.mertbozkurt.AppConfig;

import java.util.ArrayList;
import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.mertbozkurt.model.Employee;

@Configuration
public class AppConfig {

	@Bean
	public List<Employee> employeeList(){
		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(new Employee("1","mert","bozkurt"));
		employeeList.add(new Employee("2","egemen","iç"));
		employeeList.add(new Employee("3","berke","alabaş"));
		employeeList.add(new Employee("4","atakan","ünsal"));
		employeeList.add(new Employee("5","atakan","sedat"));
		
		return employeeList;
	}
}
