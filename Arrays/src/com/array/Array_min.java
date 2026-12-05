package com.array;

public class Array_min {
	public static void main(String[] args) {
		int arr[]= {55,20,45,78,66,};
		int min =arr[0];
		
		for(int i=1;i <arr.length;i++) {
			if(arr[i] <min) {
				min=arr[i];
			}
			
		}
		System.out.println("Maximum Element  ="  +min);
	}

}
