package com.array;

public class Array_Average {
	public static void main(String[] args) {
		int arr[]= {30,22,40,55,11};
		int sum=0;
		for(int i=0;i<arr.length;i++) {
			sum=sum+arr[i];
		}
		double avg=(double)sum/arr.length;
		System.out.println("Average="+ avg);
	}

}
