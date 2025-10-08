package com.streamapi;

import java.util.List;

import com.streamapi.entity.Employee;
import com.streamapi.utility.GeneratorUtil;


public class Demo3 {
	public static void main(String[] args) {
		List<Employee> employeeList = GeneratorUtil.populateEmployees();
		System.out.println("---DISTINCT---");
		//Create a stream from given list
		//Filter distinct employees
		//Print the employees
		//distinct uses equal(Object) so override equal and has-code method
		employeeList.stream().distinct().forEach(System.out::println);
	}
}