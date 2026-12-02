package com.practise;

public class Tester extends Employee {

	public Tester(String name, double basicSalary) {
		super(name, basicSalary);
	}
	@Override
	double calculateSalary() {
		return basicSalary+(basicSalary*10/100);
		
	}

}
