package com.array;



public class Array_Copy {
	public static void main(String[] args) {
		int a[]= {10,15,20,25,30};
		int b[]= new int[a.length];
		
		for(int i=0;i<a.length;i++) {
			b[i]=a[i];
			
		}
		System.out.println("Copiedn Array");
		for(int i=0;i<b.length;i++) {
			System.out.println(b[i]);
		}
	}
	

}
