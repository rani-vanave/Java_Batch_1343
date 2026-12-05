package com.array;

public class Array_Search {
	public static void main(String[] args) {
		int b[]= {4,6,7,12,25,5,};
		
		int search=7;
		boolean found=false;
		for(int i=0;i<b.length;i++) {
			if(b[i]==search) {
				found=true;
			}
		}
		if(found) {
			System.out.println("Element Found");
			
		}else {
			System.out.println("Not Found");
		}
	}

}
