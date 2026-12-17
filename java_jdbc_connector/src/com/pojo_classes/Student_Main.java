package com.pojo_classes;

public class Student_Main {


    public static void main(String[] args) {

        // Object creation using constructor
        Student s = new Student(101, "Rani", 22, "Pune");

        // Display object data
        System.out.println(s);

        // Update data using setter
        s.setName("Rani Vanave");

        // Access data using getter
        System.out.println("Student Name: " + s.getName());

        // Display updated object
        System.out.println(s);
    }
}


