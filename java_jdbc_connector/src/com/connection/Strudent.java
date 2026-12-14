package com.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class Strudent {
	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/batch1343","root","root");
		Statement s = c.createStatement();
		s.executeUpdate("insert into student(id,stdname,city)values(2,'rani','pune')");
		System.out.println("Inserted...!");
		c.close();
		
	}
	

}
