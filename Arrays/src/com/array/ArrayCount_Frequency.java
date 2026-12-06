package com.array;

public class ArrayCount_Frequency {
	public static void main(String[] args) {
		int a[]= {20,4,9,20,4,23,90};
		for(int i=0;i<a.length;i++) {
			
			boolean found =false;
			for(int k=0;k<i;k++) {
				if(a[i]==a[k]) {
					found=true;
					break;
				}
			}
			if(!found) {
				int count=0;
				for(int j=0;j<a.length;j++) {
					if(a[i]==a[j]) {
						count++;
						
					}
				}
				System.out.println(a[i]+ " " +count);
			}
		}
	}

}
