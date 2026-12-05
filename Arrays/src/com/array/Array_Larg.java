package com.array;

public class Array_Larg {
	public static void main(String[] args) {
		int a[]= {20,30,60,80,101};
		int max=a[0];
		for(int i=0;i<a.length;i++) {
			if(a[i]>max) {
				max=a[i];
			}
		}
		System.out.println("Lagest Number : " +max);
	}

}
