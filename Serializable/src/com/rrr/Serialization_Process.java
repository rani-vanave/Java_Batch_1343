package com.rrr;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serialization_Process {
	public static void main(String[] args) throws IOException{
		
Student s= new Student(101, "Rani", 21, "Female","rani@gmail.com",9573890123l , "Beed",  "pune", "Java", "IT", "TKA", "Sppu", 35000.00,  "14-08-2026", "2026") ;


		FileOutputStream file =new FileOutputStream("C:/New folder/empData.txt");
		ObjectOutputStream obj=new ObjectOutputStream(file);
		
		obj.writeObject(s);
		System.out.println("File generated successfully...!");
		obj.close();
		file.close();

	}
}


