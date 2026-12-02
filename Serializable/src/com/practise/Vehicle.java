package com.practise;

public class Vehicle {
	int vehicleNumber;
	String brand;
	double rentalPrice;
	public Vehicle(int vehicleNumber, String brand, double rentalPrice) {
		super();
		this.vehicleNumber = vehicleNumber;
		this.brand = brand;
		this.rentalPrice = rentalPrice;
	}
	void calculateRent(int days) {
		if(days<=0) {
			System.out.println("Invalid rental days");
		}else {
			double total=rentalPrice*days;
			if(days>15) {
				total=total-(total*20/100);
			}else if(days>7) {
				total=total-(total*10/100);
			}
			System.out.println("Vehicle Number : "+ vehicleNumber);
			System.out.println("Brand : " + brand);
			System.out.println("RentalPrice : " + rentalPrice);
		}
		
	}

}
