package com.practise;

public class EmployeeMain {
	public static void main(String[] args) {
		Employee e1=new Manager("Nikhil", 70000);
		Employee e2=new Developer("Amit", 40000.00);
		Employee e3=new Tester("Rani",35000);
		
		System.out.println("Manger Salary : " + e1.calculateSalary());
		System.out.println("Developer Salary : " + e2.calculateSalary());
		System.out.println("Tester Salary : " + e3.calculateSalary());
	}

}
