package com.practise;

public class Employee {
	String name;
	double basicSalary;
	public Employee(String name, double basicSalary) {
		super();
		this.name = name;
		this.basicSalary = basicSalary;
	}
	double calculateSalary() {
		return basicSalary;
	}

}
