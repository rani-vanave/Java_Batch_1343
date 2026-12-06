package com.array;

public class Array_duplicate {
	public static void main(String[] args) {
		int arr[]= {20,15,10,5,10,15,20};
		for(int i=0;i<arr.length;i++) {
			
			for(int j=0;j<i;j++) {
				
				if(arr[i]==arr[j]) {
					System.out.println(arr[i]);
					break;
				}
			}
			
			}
		}
	}
	

