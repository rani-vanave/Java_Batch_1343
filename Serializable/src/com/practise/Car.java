package com.practise;

public class Car extends Vehicle {

	public Car(int vehicleNumber, String brand, double rentalPrice) {
		super(vehicleNumber, brand, rentalPrice);
	}
	
	@Override
	void calculateRent(int days) {
		System.out.println("Car Rental Details");
		super.calculateRent(days);
	}

}
