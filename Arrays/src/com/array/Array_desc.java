package com.array;

public class Array_desc {
	public static void main(String[] args) {
		int a[]= {34,50,36,40,11,56,98,54};
		
		for(int i=0;i<a.length;i++) {
			for(int j=i+1;j<a.length;j++) {
				if(a[i]<a[j]) {
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
				
				
			}
		}
		for(int i=0;i<a.length;i++) {
			System.out.println(a[i]+"");
		}
	}

}
