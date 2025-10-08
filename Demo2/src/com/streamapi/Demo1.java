package com.streamapi;

import java.util.List;

import com.streamapi.entity.Employee;
import com.streamapi.utility.GeneratorUtil;


public class Demo1 {
	public static void main(String[] args) {
		List<Employee> employeeList = GeneratorUtil.populateEmployees();
		System.out.println("---ITERATE---");
		// Create a stream from given list
		// Print the employees
		employeeList.stream().forEach(System.out::println);
	}
}