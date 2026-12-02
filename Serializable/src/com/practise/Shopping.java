package com.practise;
import java.util.Scanner;

public class Shopping {


	

	    void calculatePrice(int price) {
	        calculate(price, 1, 0);
	    }

	    void calculatePrice(int price, int quantity) {
	        calculate(price, quantity, 0);
	    }

	    void calculatePrice(int price, int quantity, int discount) {
	        calculate(price, quantity, discount);
	    }

	    void calculate(int price, int quantity, int discount) {

	        int total = price * quantity;
	        double offerDiscount = 0;

	        if (total > 10000) {
	            offerDiscount = total * 0.20;
	        }
	        else if (total > 5000) {
	            offerDiscount = total * 0.10;
	        }

	        double amount = total - offerDiscount;

	        double additionalDiscount =
	                amount * discount / 100.0;

	        double finalPrice = amount - additionalDiscount;

	        System.out.println("\nTotal Price: " + total);
	        System.out.println("Offer Discount: " + offerDiscount);
	        System.out.println("Additional Discount: " + discount + "%");
	        System.out.println("Final Price: " + finalPrice);
	    }

	    void selectPayment(Scanner sc) {

	        System.out.println("\nSelect Payment Method:");
	        System.out.println("1. UPI");
	        System.out.println("2. Credit Card");
	        System.out.println("3. Cash on Delivery");

	        System.out.print("Enter choice: ");

	        int choice = sc.nextInt();

	        switch (choice) {

	            case 1:
	                System.out.println("UPI Payment Selected");
	                break;

	            case 2:
	                System.out.println("Credit Card Selected");
	                break;

	            case 3:
	                System.out.println("Cash on Delivery Selected");
	                break;

	            default:
	                System.out.println("Invalid Payment Option!");
	        }
	    }
	

	

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        Shopping shop = new Shopping();

	        // Method Overloading

	        shop.calculatePrice(4000);

	        shop.calculatePrice(2000, 3);

	        shop.calculatePrice(3000, 4, 5);

	        // Payment selection only once

	        shop.selectPayment(sc);

	        sc.close();
	    }
	}
		
	
