package com.connection;

public class Encap_Employee {
	 private int empId;
	 private String empName;
	 private String city;
	 private double salary;
	 private String dept;
	 public Encap_Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	 public Encap_Employee(int empId, String empName, String city, double salary, String dept) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.city = city;
		this.salary = salary;
		this.dept = dept;
	}
	 public int getEmpId() {
		return empId;
	}
	 public void setEmpId(int empId) {
		 this.empId = empId;
	 }
	 public String getEmpName() {
		 return empName;
	 }
	 public void setEmpName(String empName) {
		 this.empName = empName;
	 }
	 public String getCity() {
		 return city;
	 }
	 public void setCity(String city) {
		 this.city = city;
	 }
	 public double getSalary() {
		 return salary;
	 }
	 public void setSalary(double salary) {
		 this.salary = salary;
	 }
	 public String getDept() {
		 return dept;
	 }
	 public void setDept(String dept) {
		 this.dept = dept;
	 }
	 @Override
	 public String toString() {
		return "Encap_Employee [empId=" + empId + ", empName=" + empName + ", city=" + city + ", salary=" + salary
				+ ", dept=" + dept + "]";
	 }
	 
	 
	 

}
