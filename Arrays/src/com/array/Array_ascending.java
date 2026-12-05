package com.array;

public class Array_ascending {
	public static void main(String[] args) {
		int a[]= {3,5,8,9,25,70,89};
		
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]>a[j]) {
					int tepm=a[i];
					a[i]=a[j];
					int temp = 0;
					a[j]=temp;
				}
			}
			
		}
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]+"");  
			
	
		}
	}

}
