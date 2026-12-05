package com.array;

public class Array_EvenOdd {
	public static void main(String[] args) {
		int arr[]= {2,9,7,8,40,6,1};
		int even=0;
		int odd=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				even++;
			}else {
				odd++;
			}
		}
		System.out.println("Even Number :" + even);
		System.out.println("Odd Number : " + odd);
	}

}
