package com.rrr;

import java.io.Serializable;

public class Student implements  Serializable{
	int studentId;
	String studentName;
	int age;
	String gender;
	String email;
	long mobileNumber;
	String address;
	String city;
	String course;
	String department;
	String institute;
	String univercity;
	double fees;
	String admissionDate;
	String academicYear;
	
public Student(int studentId, String studentName, int age, String gender, String email, long mobileNumber,
			String address, String city, String course, String department, String institute, String univercity,
			double fees, String admissionDate, String academicYear) {
		super();
		this.studentId = studentId;
		this.studentName = studentName;
		this.age = age;
		this.gender = gender;
		this.email = email;
		this.mobileNumber = mobileNumber;
		this.address = address;
		this.city = city;
		this.course = course;
		this.department = department;
		this.institute = institute;
		this.univercity = univercity;
		this.fees = fees;
		this.admissionDate = admissionDate;
		this.academicYear = academicYear;
	}
}