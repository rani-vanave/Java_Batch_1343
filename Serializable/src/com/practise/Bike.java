package com.practise;

public class Bike extends Vehicle {

	public Bike(int vehicleNumber, String brand, double rentalPrice) {
		super(vehicleNumber, brand, rentalPrice);
	}
	@Override
	void calculateRent(int days) {
		System.out.println("Bike Rental Details");
		super.calculateRent(days);
	}

}
