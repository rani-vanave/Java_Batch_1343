package com.practise;

public class VehicleMain {
	public static void main(String[] args) {
		Vehicle v1=new Car(101, "Tata", 2000);
		Vehicle v2= new Bike(102, "Honda", 500);
		v1.calculateRent(10);
		System.out.println("-----------");
		v2.calculateRent(20);
	}

}
