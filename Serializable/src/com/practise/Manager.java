package com.practise;

public class Manager extends Employee {

	public Manager(String name, double basicSalary) {
		super(name, basicSalary);
	}
	@Override
	double calculateSalary() {
		return basicSalary+(basicSalary*30/100);
	}
	

}
