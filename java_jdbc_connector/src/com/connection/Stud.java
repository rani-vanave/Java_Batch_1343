package com.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Stud {
	public static void insertData() throws Exception {
		Class.forName("com.mysql..cj.jdbc.Driver");
	Connection	c=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343\", \"root\", \"root");
	Statement s=c.createStatement();
	int checked =s.executeUpdate("insert into std values(1,'rahul','nsk')");
	if(checked >0) {
		System.out.println("Inserted");
	}else {
		System.out.println("Fail");
	}
	
	c.close();
		
		
		
	}

}
