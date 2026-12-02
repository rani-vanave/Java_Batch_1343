package com.practise;

public class Developer extends Employee{

	public Developer(String name, double basicSalary) {
		super(name, basicSalary);
	}
@Override
double calculateSalary() {
	return basicSalary+(basicSalary*20/100);
}
}
